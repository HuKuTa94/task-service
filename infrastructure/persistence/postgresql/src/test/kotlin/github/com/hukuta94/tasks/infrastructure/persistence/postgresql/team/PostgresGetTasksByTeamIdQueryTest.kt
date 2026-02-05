@file:Suppress("VarCouldBeVal", "Reason: test configuration")

package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.priority
import github.com.hukuta94.tasks.core.domain.teamId
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.PostgresqlTestContext
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.TestConfiguration
import io.kotest.core.spec.style.StringSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.shouldBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ContextConfiguration

@ContextConfiguration(classes = [TestConfiguration::class])
class PostgresGetTasksByTeamIdQueryTest : StringSpec() {

    @Autowired
    private lateinit var query: PostgresGetTasksByTeamIdQuery

    @Autowired
    private lateinit var context: PostgresqlTestContext

    init {
        extension(SpringExtension())

        beforeEach {
            context.clearAllTables()
        }

        "returns tasks when team exists" {
            val team = context.addTeam(3)

            val result = query(team.id)

            result.size shouldBe 3
            result.forEachIndexed { index, task ->
                val expected = team.tasks[index]
                task.id shouldBe expected.id.value
                task.teamId shouldBe team.id.value
                task.name shouldBe expected.name.value
                task.description shouldBe expected.description.value
                task.priority shouldBe expected.priority.value
            }
        }

        "returns empty list when team has no tasks" {
            val team = context.addTeam()
            team.tasks.forEach { team.removeTask(it.id) }
            context.updateTeam(team)

            val result = query(team.id)

            result shouldBe emptyList()
        }

        "returns empty list when team does not exist" {
            val result = query(teamId())

            result shouldBe emptyList()
        }

        "does not return tasks from another team" {
            val team1 = context.addTeam(2)
            context.addTeam(3)

            val result = query(team1.id)

            result.size shouldBe 2
            result.all { it.teamId == team1.id.value } shouldBe true
        }

        "returns tasks sorted by priority" {
            val team = context.addTeam(3)
            val lastTask = team.tasks.last()
            team.updateTaskPriority(lastTask.id, priority(1))
            context.updateTeam(team)

            val result = query(team.id)

            result.map { it.priority } shouldBe listOf(1, 2, 3)
        }

        "returns latest state after task name/description update" {
            val team = context.addTeam(1)
            val task = team.tasks.first()
            val newName = notEmptyLimitedString("Updated name")
            val newDescription = notEmptyLimitedString("Updated description")

            task.update(
                name = newName,
                description = newDescription
            )
            context.updateTask(task)
            val result = query(team.id)

            result.first().apply {
                name shouldBe newName.value
                description shouldBe newDescription.value
            }
        }

        "does not return deleted tasks" {
            val team = context.addTeam(3)
            val deletedTask = team.tasks.first()
            team.removeTask(deletedTask.id)
            context.updateTeam(team)

            val result = query(team.id)

            result.size shouldBe 2
            result.none { it.id == deletedTask.id.value } shouldBe true
        }
    }
}
