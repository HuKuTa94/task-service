@file:Suppress("VarCouldBeVal", "Reason: test configuration")

package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.domain.teamId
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
class PostgresFindTeamByIdTest : StringSpec() {

    @Autowired
    private lateinit var find: PostgresFindTeamById

    @Autowired
    private lateinit var context: PostgresqlTestContext

    init {
        extension(SpringExtension())

        beforeEach {
            context.clearAllTables()
        }

        "returns null when team does not exist" {
            val result = find(teamId())

            result shouldBe null
        }

        "finds team with single task" {
            val team = context.addTeam()
            val task = team.tasks.first()

            val result = find(team.id)

            result shouldNotBe null
            result!!.id shouldBe team.id
            result.tasks.size shouldBe 1
            result.tasks.first().apply {
                name shouldBe task.name
                description shouldBe task.description
                priority shouldBe task.priority
            }
        }

        "finds team with multiple tasks" {
            val taskCount = 5
            val team = context.addTeam(taskCount)

            val result = find(team.id)

            result shouldNotBe null
            result?.tasks?.size shouldBe taskCount
        }

        "finds correct team version" {
            val team = context.addTeam(2)

            val result = find(team.id)

            result shouldNotBe null
            result?.version shouldBe team.version
        }

        "restores task priorities correctly" {
            val team = context.addTeam(5)

            val result = find(team.id)

            result shouldNotBe null
            result?.tasks?.map { it.priority.value } shouldBe team.tasks.map { it.priority.value }
        }

        "returns only tasks belonging to requested team" {
            val team1 = context.addTeam(2)
            context.addTeam(3)

            val result = find(team1.id)

            result shouldNotBe null
            result!!.tasks.size shouldBe 2
            result.tasks.map { it.id } shouldContainExactlyInAnyOrder team1.tasks.map { it.id }
        }

        "multiple reads return identical aggregate" {
            val team = context.addTeam(3)

            val first = find(team.id)
            val second = find(team.id)

            first shouldNotBe null
            second shouldNotBe null
            first?.id shouldBe second?.id
        }
    }
}
