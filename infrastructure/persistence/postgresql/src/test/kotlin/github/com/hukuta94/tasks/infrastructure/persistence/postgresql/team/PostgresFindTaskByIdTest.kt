@file:Suppress("VarCouldBeVal", "Reason: test configuration")

package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.domain.priority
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
class PostgresFindTaskByIdTest : StringSpec() {

    @Autowired
    private lateinit var find: PostgresFindTaskById

    @Autowired
    private lateinit var context: PostgresqlTestContext

    init {
        extension(SpringExtension())

        beforeEach {
            context.clearAllTables()
        }

        "finds task when it exists" {
            val team = context.addTeam()
            val expectedTask = team.tasks.first()

            val result = find(expectedTask.id)

            result!! shouldNotBe null
            result.id shouldBe expectedTask.id
            result.name shouldBe expectedTask.name
            result.description shouldBe expectedTask.description
            result.priority shouldBe expectedTask.priority
        }

        "returns null when task does not exist" {
            val result = find(taskId())

            result shouldBe null
        }

        "returns correct task when team has multiple tasks" {
            val team = context.addTeam(5)
            val expectedTask = team.tasks[2]

            val result = find(expectedTask.id)

            result!! shouldNotBe null
            result.id shouldBe expectedTask.id
        }

        "does not mix tasks between teams" {
            val team1 = context.addTeam(2)
            context.addTeam(2)
            val taskFromTeam1 = team1.tasks.first()

            val result = find(taskFromTeam1.id)

            result!! shouldNotBe null
            result.id shouldBe taskFromTeam1.id
        }

        "returns updated task after save" {
            val team = context.addTeam(3)
            val task = team.tasks.last()
            val priority = priority(1)
            team.updateTaskPriority(task.id, priority)
            context.updateTeam(team)

            val result = find(task.id)

            result!! shouldNotBe null
            result.id shouldBe task.id
            result.name shouldBe task.name
            result.description shouldBe task.description
            result.priority shouldBe priority
        }
    }
}
