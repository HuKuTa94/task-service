package github.com.hukuta94.tasks.core.application.usecase.team

import arrow.core.Either
import github.com.hukuta94.tasks.core.application.port.team.MockFindTeamByTaskId
import github.com.hukuta94.tasks.core.application.port.team.MockSaveTeam
import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.taskId
import github.com.hukuta94.tasks.core.domain.team
import github.com.hukuta94.tasks.core.domain.teamWithTasks
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe

class RemoveTaskUseCaseTest : StringSpec({

    "returns error when team is not found" {
        val taskId = taskId()
        val findTeam = MockFindTeamByTaskId(result = null)
        val saveTeam = MockSaveTeam()
        val usecase = RemoveTaskUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        val result = usecase(taskId)

        result shouldBe Either.Left(RemoveTaskUseCaseError.TeamNotFound)
        findTeam.verifyInvoked(taskId = taskId)
        saveTeam.verifyInvoked(expectedCalls = 0)
    }

    "returns error when task is not found" {
        val taskId = taskId()
        val team = teamWithTasks(1)
        val findTeam = MockFindTeamByTaskId(result = team)
        val saveTeam = MockSaveTeam()
        val usecase = RemoveTaskUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        val result = usecase(taskId)

        result shouldBe Either.Left(RemoveTaskUseCaseError.TaskNotFound)
        findTeam.verifyInvoked(taskId = taskId)
        saveTeam.verifyInvoked(expectedCalls = 0)
    }

    "removes task when it exists" {
        val team = team()
        val taskId = team.addTask(
            name = notEmptyLimitedString(),
            description = notEmptyLimitedString(),
        )
        val findTeam = MockFindTeamByTaskId(result = team)
        val saveTeam = MockSaveTeam()
        val usecase = RemoveTaskUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        val result = usecase(taskId = taskId,)

        result.shouldBeRight()
        team.tasks shouldHaveSize 0
        findTeam.verifyInvoked(taskId = taskId)
        saveTeam.verifyInvoked(expectedCalls = 1)
    }
})
