@file:Suppress("VarCouldBeVal", "Reason: test configuration")

package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.priority
import github.com.hukuta94.tasks.core.domain.teamWithTasks
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.OptimisticLockException
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.PostgresqlTestContext
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.TestConfiguration
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.StringSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ContextConfiguration

@ContextConfiguration(classes = [TestConfiguration::class])
class PostgresSaveTeamTest : StringSpec() {

    @Autowired
    private lateinit var save: PostgresSaveTeam

    @Autowired
    private lateinit var context: PostgresqlTestContext

    init {
        extension(SpringExtension())

        beforeEach {
            context.clearAllTables()
        }

        "saves new team when it does not exist" {
            // given
            val taskCount = 5
            val team = teamWithTasks(taskCount)

            // when
            save(team)
            val result = context.findTeam(team.id)

            // then
            result!! shouldNotBe null
            result.id shouldBe team.id
            result.tasks.size shouldBe taskCount
            result.version.value shouldBe taskCount
        }

        "saves team when it already exists" {
            // given
            val team = context.addTeam()
            val version = team.version

            team.addTask(
                name = notEmptyLimitedString(),
                description = notEmptyLimitedString(),
            )

            // when
            save(team)
            val result = context.findTeam(team.id)

            // then
            result!! shouldNotBe null
            result.id shouldBe team.id
            result.tasks.size shouldBe 2
            result.version shouldBe version.next()
        }

        "saves team when one task was removed" {
            // given
            val team = context.addTeam(2)
            val version = team.version

            // when
            team.removeTask(team.tasks.first().id)
            save(team)
            val result = context.findTeam(team.id)

            // then
            result!! shouldNotBe null
            result.id shouldBe team.id
            result.tasks.size shouldBe 1
            result.version shouldBe version.next()
        }

        "saves team when task priority was changed" {
            // given
            val taskCount = 5
            val team = context.addTeam(taskCount)
            val task = team.tasks.last()
            val version = team.version

            // when
            team.updateTaskPriority(task.id, priority(1))
            save(team)
            val result = context.findTeam(team.id)

            // then
            result!! shouldNotBe null
            result.id shouldBe team.id
            result.version shouldBe version.next()
            result.tasks.size shouldBe taskCount
            result.tasks.first().apply {
                id shouldBe task.id
                priority.value shouldBe 1
                name shouldBe task.name
                description shouldBe task.description
            }
        }

        "optimistic locking fails when version mismatch" {
            // given
            val team = context.addTeam()
            context.increaseTeamVersion(team.id.value)
            team.addTask(
                name = notEmptyLimitedString(),
                description = notEmptyLimitedString(),
            )

            // when & then
            shouldThrow<OptimisticLockException> {
                save(team)
            }
        }

        "round trip consistency test" {
            // given
            val team = context.addTeam(2)

            // when
            val reloaded = context.findTeam(team.id)!!
            save(reloaded)
            val result = context.findTeam(team.id)!!

            // then
            result shouldNotBe null
            result.id shouldBe reloaded.id
            result.version.value shouldBe reloaded.version.value
        }
    }
}
