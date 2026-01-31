package github.com.hukuta94.tasks.core.domain.team

import github.com.hukuta94.tasks.core.domain.minPriority
import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.team
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe

class TeamCreateTaskTest : StringSpec({

    "creates a new task with min priority value when no more tasks exist" {
        val team = team()
        val name = notEmptyLimitedString("Task name")
        val description = notEmptyLimitedString("Task description")

        val taskId = team.addTask(
            name = name,
            description = description,
        )

        team.tasks shouldHaveSize 1
        team.tasks.first().also {
            it.id shouldBe taskId
            it.name shouldBe name
            it.description shouldBe description
            it.priority shouldBe minPriority()
        }
    }

    "creates a new task with next priority when more tasks exist" {
        val team = team().apply {
            addTask(
                name = notEmptyLimitedString("Existing task"),
                description = notEmptyLimitedString("Existing task description"),
            )
        }
        val newTaskName = notEmptyLimitedString("New task")
        val newTaskDescription = notEmptyLimitedString("New task description")

        val newTaskId = team.addTask(
            name = newTaskName,
            description = newTaskDescription,
        )

        team.tasks shouldHaveSize 2
        team.tasks[1].also {
            it.id shouldBe newTaskId
            it.name shouldBe newTaskName
            it.description shouldBe newTaskDescription
            it.priority.value shouldBe 2
        }
    }

    "keeps task insertion order" {
        val team = team()

        val firstId = team.addTask(
            name = notEmptyLimitedString(),
            description = notEmptyLimitedString(),
        )
        val secondId = team.addTask(
            name = notEmptyLimitedString(),
            description = notEmptyLimitedString(),
        )

        team.tasks.map { it.id } shouldBe listOf(firstId, secondId)
    }
})
