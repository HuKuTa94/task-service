@file:Suppress("VarCouldBeVal", "Reason: test configuration")

package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.domain.taskId
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.PostgresqlTestContext
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.TestConfiguration
import io.kotest.core.spec.style.StringSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ContextConfiguration

@ContextConfiguration(classes = [TestConfiguration::class])
class PostgresFindTeamByTaskIdTest : StringSpec() {

    @Autowired
    private lateinit var find: PostgresFindTeamByTaskId

    @Autowired
    private lateinit var context: PostgresqlTestContext

    init {
        extension(SpringExtension())

        beforeEach {
            context.clearAllTables()
        }

        "returns null when task does not exist" {
            val result = find(taskId())

            result shouldBe null
        }

        "finds team when task exists" {
            val team = context.addTeam(3)
            val task = team.tasks.first()

            val result = find(task.id)

            result!! shouldNotBe null
            result.id shouldBe team.id
            result.tasks.size shouldBe 3
        }

        "finds correct version" {
            val team = context.addTeam(2)
            val task = team.tasks.first()

            val result = find(task.id)

            result!! shouldNotBe null
            result.version shouldBe team.version
        }

        "finds all tasks of team not only requested one" {
            val team = context.addTeam(4)
            val task = team.tasks.first()

            val result = find(task.id)

            result!! shouldNotBe null
            result.tasks.map { it.id } shouldContainExactlyInAnyOrder team.tasks.map { it.id }
        }

        "does not mix tasks from other teams" {
            val team1 = context.addTeam(2)
            context.addTeam(3)

            val task = team1.tasks.first()

            val result = find(task.id)

            result!! shouldNotBe null
            result.id shouldBe team1.id
            result.tasks.size shouldBe 2
        }

        "finds same aggregate on repeated calls" {
            val team = context.addTeam(2)
            val task = team.tasks.first()

            val first = find(task.id)
            val second = find(task.id)

            first?.id shouldBe second?.id
        }

        "finds team when task is last in collection" {
            val team = context.addTeam(5)
            val task = team.tasks.last()

            val result = find(task.id)

            result!! shouldNotBe null
            result.id shouldBe team.id
        }
    }
}
