package github.com.hukuta94.tasks.core.application.usecase.team

import github.com.hukuta94.tasks.core.application.port.team.MockFindTeamById
import github.com.hukuta94.tasks.core.application.port.team.MockSaveTeam
import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.team
import github.com.hukuta94.tasks.core.domain.teamId
import io.kotest.core.spec.style.StringSpec

class CreateTaskUseCaseTest : StringSpec({

    "creates new task when team is not found" {
        val teamId = teamId()
        val taskName = notEmptyLimitedString()
        val taskDesc = notEmptyLimitedString()
        val findTeam = MockFindTeamById(result = null)
        val saveTeam = MockSaveTeam()
        val usecase = CreateTaskUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        usecase(
            teamId = teamId,
            name = taskName,
            description = taskDesc,
        )

        findTeam.verifyInvoked(teamId = teamId)
        saveTeam.verifyInvoked()
    }

    "creates new task when team exists" {
        val team = team()
        val taskName = notEmptyLimitedString()
        val taskDesc = notEmptyLimitedString()
        val findTeam = MockFindTeamById(result = team)
        val saveTeam = MockSaveTeam()
        val usecase = CreateTaskUseCase(
            findTeam = findTeam,
            saveTeam = saveTeam,
        )

        usecase(
            teamId = team.id,
            name = taskName,
            description = taskDesc,
        )

        findTeam.verifyInvoked(teamId = team.id)
        saveTeam.verifyInvoked()
    }
})
