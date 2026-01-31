package github.com.hukuta94.tasks.core.domain.team

import github.com.hukuta94.tasks.core.domain.taskId
import github.com.hukuta94.tasks.core.domain.teamWithTasks
import io.kotest.assertions.arrow.core.shouldBeLeft
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.int
import io.kotest.property.checkAll

class TeamRemoveTaskTest : StringSpec({

    "keeps priorities sequential after removing any task" {
        checkAll(
            genA = Arb.int(min = 1, max = 20),
        ) { taskCount ->

            val team = teamWithTasks(taskCount)
            val taskToRemove = team.tasks.random()

            team.removeTask(taskToRemove.id).shouldBeRight()

            team.tasks shouldHaveSize (taskCount - 1)
            team.tasks.map { it.priority.value } shouldBe (1 until taskCount).toList()
        }
    }

    "removes task from the middle and shifts priorities correctly" {
        val team = teamWithTasks(5)
        val taskToRemove = team.tasks[2] // priority = 3

        val result = team.removeTask(taskToRemove.id)

        result.shouldBeRight()
        team.tasks shouldHaveSize 4
        team.tasks.none { it.id == taskToRemove.id } shouldBe true
        team.tasks.map { it.priority.value } shouldBe listOf(1, 2, 3, 4)
    }

    "removes first task and shifts all priorities down" {
        val team = teamWithTasks(4)
        val firstTask = team.tasks.first()

        val result = team.removeTask(firstTask.id)

        result.shouldBeRight()
        team.tasks shouldHaveSize 3
        team.tasks.map { it.priority.value } shouldBe listOf(1, 2, 3)
    }

    "removes last task without shifting other priorities" {
        val team = teamWithTasks(4)
        val lastTask = team.tasks.last()

        val result = team.removeTask(lastTask.id)

        result.shouldBeRight()
        team.tasks shouldHaveSize 3
        team.tasks.map { it.priority.value } shouldBe listOf(1, 2, 3)
    }

    "removes the only task from team" {
        val team = teamWithTasks(1)
        val onlyTask = team.tasks.first()

        val result = team.removeTask(onlyTask.id)

        result.shouldBeRight()
        team.tasks shouldBe emptyList()
    }

    "returns error when task does not exist" {
        val team = teamWithTasks(3)

        val result = team.removeTask(taskId())

        result shouldBeLeft RemoveTaskError.TaskNotFound
        team.tasks shouldHaveSize 3
    }
})
