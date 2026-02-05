@file:Suppress("VarCouldBeVal", "Reason: test configuration")

package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.taskId
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.PostgresqlTestContext
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.TestConfiguration
import io.kotest.core.spec.style.StringSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ContextConfiguration

@ContextConfiguration(classes = [TestConfiguration::class])
class PostgresGetTaskByIdQueryTest : StringSpec() {

    @Autowired
    private lateinit var query: PostgresGetTaskByIdQuery

    @Autowired
    private lateinit var context: PostgresqlTestContext

    init {
        extension(SpringExtension())

        beforeEach {
            context.clearAllTables()
        }

        "returns task when it exists" {
            val team = context.addTeam()
            val task = team.tasks.first()

            val result = query(task.id)

            result!! shouldNotBe null
            result.id shouldBe task.id.value
            result.teamId shouldBe team.id.value
            result.name shouldBe task.name.value
            result.description shouldBe task.description.value
            result.priority shouldBe task.priority.value
        }

        "returns null when task does not exist" {
            val result = query(taskId())

            result shouldBe null
        }

        "returns correct task when team has multiple tasks" {
            val team = context.addTeam(5)
            val expected = team.tasks[2]

            val result = query(expected.id)

            result!! shouldNotBe null
            result.id shouldBe expected.id.value
            result.priority shouldBe expected.priority.value
        }

        "does not return other team tasks" {
            val team1 = context.addTeam(2)
            context.addTeam(2)

            val taskFromTeam1 = team1.tasks.first()

            val result = query(taskFromTeam1.id)

            result!! shouldNotBe null
            result.teamId shouldBe team1.id.value
        }

        "returns null after task was deleted" {
            val team = context.addTeam(2)
            val taskToDelete = team.tasks.first()
            team.removeTask(taskToDelete.id)
            context.updateTeam(team)

            val result = query(taskToDelete.id)

            result shouldBe null
        }

        "returns latest state after task update" {
            val team = context.addTeam(1)
            val task = team.tasks.first()
            val newName = notEmptyLimitedString("New name")
            val newDescription = notEmptyLimitedString("New description")

            task.update(
                name = newName,
                description = newDescription,
            )
            context.updateTask(task)
            val result = query(task.id)

            result!! shouldNotBe null
            result.name shouldBe newName.value
            result.description shouldBe newDescription.value
        }
    }
}
