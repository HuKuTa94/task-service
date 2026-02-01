package github.com.hukuta94.tasks.core.application.usecase.team

import arrow.core.Either
import github.com.hukuta94.tasks.core.application.port.team.MockFindTeamByTaskId
import github.com.hukuta94.tasks.core.application.port.team.MockSaveTeam
import github.com.hukuta94.tasks.core.domain.priority
import github.com.hukuta94.tasks.core.domain.taskId
import github.com.hukuta94.tasks.core.domain.teamWithTasks
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class UpdateTaskPriorityUseCaseTest : StringSpec({

    "fails when task is not found and team does not exist" {
        val taskId = taskId()
        val findTeam = MockFindTeamByTaskId(result = null)
        val saveTeam = MockSaveTeam()
        val usecase = UpdateTaskPriorityUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        val result = usecase(
            taskId = taskId,
            priority = priority(2)
        )

        result shouldBe Either.Left(UpdateTaskPriorityUseCaseError.TaskNotFound)
        findTeam.verifyInvoked(taskId = taskId)
        saveTeam.verifyInvoked(expectedCalls = 0)
    }

    "fails when task is not found and team exists" {
        val taskId = taskId()
        val team = teamWithTasks(3)
        val findTeam = MockFindTeamByTaskId(result = team)
        val saveTeam = MockSaveTeam()
        val usecase = UpdateTaskPriorityUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        val result = usecase(
            taskId = taskId,
            priority = priority(2)
        )

        result shouldBe Either.Left(UpdateTaskPriorityUseCaseError.TaskNotFound)
        findTeam.verifyInvoked(taskId = taskId)
        saveTeam.verifyInvoked(expectedCalls = 0)
    }

    "fails when task and team are exist but new priority is not correct" {
        val team = teamWithTasks(5)
        val task = team.tasks.first()
        val oldPriority = task.priority
        val priority = priority(6)
        val findTeam = MockFindTeamByTaskId(result = team)
        val saveTeam = MockSaveTeam()
        val usecase = UpdateTaskPriorityUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        val result = usecase(
            taskId = task.id,
            priority = priority,
        )

        result shouldBe Either.Left(UpdateTaskPriorityUseCaseError.PriorityIsOutOfBound)
        task.priority shouldBe oldPriority
        findTeam.verifyInvoked(taskId = task.id)
        saveTeam.verifyInvoked(expectedCalls = 0)
    }

    "updates task priority when it exists and correct" {
        val team = teamWithTasks(5)
        val task = team.tasks.last()
        val priority = priority(1)
        val findTeam = MockFindTeamByTaskId(result = team)
        val saveTeam = MockSaveTeam()
        val usecase = UpdateTaskPriorityUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        val result = usecase(
            taskId = task.id,
            priority = priority,
        )

        result.shouldBeRight()
        task.priority shouldBe priority
        findTeam.verifyInvoked(taskId = task.id)
        saveTeam.verifyInvoked(expectedCalls = 1)
    }
})
