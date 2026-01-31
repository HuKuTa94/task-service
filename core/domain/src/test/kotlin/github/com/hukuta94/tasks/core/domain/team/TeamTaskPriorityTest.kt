package github.com.hukuta94.tasks.core.domain.team

import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.priority
import github.com.hukuta94.tasks.core.domain.team
import github.com.hukuta94.tasks.core.domain.teamWithTasks
import io.kotest.assertions.arrow.core.shouldBeLeft
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class TeamTaskPriorityTest : StringSpec({

    "assigns strictly increasing priorities to tasks" {
        val taskCount = 5
        val team = teamWithTasks(taskCount)

        team.tasks.map { it.priority.value } shouldBe listOf(1, 2, 3, 4, 5)
    }

    "task priority is based on current task count, not previous priorities" {
        val team = team()

        team.addTask(
            name = notEmptyLimitedString("Task 1"),
            description = notEmptyLimitedString("Description"),
        )
        team.addTask(
            name = notEmptyLimitedString("Task 2"),
            description = notEmptyLimitedString("Description"),
        )

        team.tasks.last().priority.value shouldBe team.tasks.size
    }

    "moves task priority up correctly" {
        val taskCount = 5
        val team = teamWithTasks(taskCount)
        val taskId = team.tasks.last().id

        val result = team.updateTaskPriority(
            taskId = taskId,
            priority = priority(2),
        )

        result.shouldBeRight()
        team.tasks.map { it.priority.value } shouldBe (1..taskCount).toList()
    }

    "moves task priority down correctly" {
        val taskCount = 5
        val team = teamWithTasks(taskCount)
        val taskId = team.tasks.first().id

        val result = team.updateTaskPriority(
            taskId = taskId,
            priority = priority(4),
        )

        result.shouldBeRight()
        team.tasks.map { it.priority.value } shouldBe (1..taskCount).toList()
    }

    "does nothing if priority is unchanged" {
        val taskCount = 3
        val team = teamWithTasks(taskCount)
        val task = team.tasks[1]

        val result = team.updateTaskPriority(task.id, task.priority)

        result.shouldBeRight()
        team.tasks.map { it.priority.value } shouldBe (1..taskCount).toList()
    }

    "returns error if priority is out of bounds" {
        val taskCount = 3
        val team = teamWithTasks(taskCount)
        val taskId = team.tasks.first().id

        val result = team.updateTaskPriority(
            taskId = taskId,
            priority = priority(10)
        )

        result shouldBeLeft UpdateTaskPriorityError.PriorityIsOutOfBound
    }

    "keeps priorities sequential after reorder" {
        val taskCount = 10
        val team = teamWithTasks(taskCount)
        val taskId = team.tasks[7].id

        val result = team.updateTaskPriority(
            taskId = taskId,
            priority = priority(2),
        )

        result.shouldBeRight()
        team.tasks.map { it.priority.value } shouldBe (1..taskCount).toList()
    }
})
