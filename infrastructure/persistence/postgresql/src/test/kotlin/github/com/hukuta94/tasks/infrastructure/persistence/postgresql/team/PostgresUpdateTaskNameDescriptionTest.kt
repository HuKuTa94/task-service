@file:Suppress("VarCouldBeVal", "Reason: test configuration")

package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.task
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.PostgresqlTestContext
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.TestConfiguration
import io.kotest.core.spec.style.StringSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ContextConfiguration

@ContextConfiguration(classes = [TestConfiguration::class])
class PostgresUpdateTaskNameDescriptionTest : StringSpec() {

    @Autowired
    private lateinit var update: PostgresUpdateTaskNameDescription

    @Autowired
    private lateinit var context: PostgresqlTestContext

    init {
        extension(SpringExtension())

        beforeEach {
            context.clearAllTables()
        }

        "updates task name" {
            val team = context.addTeam()
            val task = team.tasks.first()
            val newName = notEmptyLimitedString("Updated name")
            task.update(name = newName)

            update(task)
            val result = context.findTask(task.id)

            result!! shouldNotBe null
            result.name shouldBe newName
            result.description shouldBe task.description
        }

        "updates task description" {
            val team = context.addTeam()
            val task = team.tasks.first()
            val newDesc = notEmptyLimitedString("Updated description")
            task.update(description = newDesc)

            update(task)
            val result = context.findTask(task.id)

            result!! shouldNotBe null
            result.description shouldBe task.description
            result.name shouldBe task.name
        }

        "updates both fields" {
            val team = context.addTeam()
            val task = team.tasks.first()
            val newName = notEmptyLimitedString("Updated name")
            val newDesc = notEmptyLimitedString("Updated description")
            task.update(
                name = newName,
                description = newDesc,
            )

            update(task)
            val result = context.findTask(task.id)

            result!! shouldNotBe null
            result.name shouldBe newName
            result.description shouldBe newDesc
        }

        "does not change priority" {
            val team = context.addTeam()
            val task = team.tasks.first()
            val newName = notEmptyLimitedString("Updated name")
            task.update(name = newName)

            update(task)
            val result = context.findTask(task.id)

            result!! shouldNotBe null
            result.priority shouldBe task.priority
        }

        "does not affect other tasks" {
            val team = context.addTeam(2)
            val newName = notEmptyLimitedString("Updated name")
            val taskToUpdate = team.tasks.first()
            val untouchedTask = team.tasks.last()
            taskToUpdate.update(name = newName)

            update(taskToUpdate)
            val result = context.findTask(untouchedTask.id)

            result!! shouldNotBe null
            result.id shouldBe untouchedTask.id
            result.name shouldNotBe newName
        }

        "does nothing when task does not exist" {
            val task = task()

            update(task)

            context.findTask(task.id) shouldBe null
        }

        "must be idempotent" {
            val team = context.addTeam()
            val task = team.tasks.first()
            val newName = notEmptyLimitedString("Same")
            task.update(name = newName)

            update(task)
            update(task)
            val result = context.findTask(task.id)

            result!! shouldNotBe null
            result.name shouldBe task.name
        }
    }
}
