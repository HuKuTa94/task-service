package github.com.hukuta94.tasks.core.domain.team

import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.task
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.element
import io.kotest.property.checkAll

class TaskTest : StringSpec({

    "updates only allowed fields depending on input combination" {
        val newName = notEmptyLimitedString("New name")
        val newDesc = notEmptyLimitedString("New desc")
        val variants = listOf(
            newName to null,
            newName to newDesc,
            null    to newDesc,
            null    to null,
        )

        checkAll(
            iterations = variants.size,
            genA = Arb.element(variants)
        ) { (name, desc) ->
            val task = task()
            val originalName = task.name
            val originalDescription = task.description

            task.update(
                name = name,
                description = desc,
            )

            task.name shouldBe (name ?: originalName)
            task.description shouldBe (desc ?: originalDescription)
        }
    }

    "does not change task priority on update" {
        val task = task()
        val originalPriority = task.priority

        task.update(
            name = notEmptyLimitedString("New name"),
            description = notEmptyLimitedString("New description"),
        )

        task.priority shouldBe originalPriority
    }

    "id remains the same after update" {
        val task = task()
        val originalId = task.id

        task.update(
            name = notEmptyLimitedString("Updated name"),
        )

        task.id shouldBe originalId
    }
})
