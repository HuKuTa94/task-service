package github.com.hukuta94.tasks.core.application.usecase.team

import github.com.hukuta94.tasks.core.application.port.team.FindTeamById
import github.com.hukuta94.tasks.core.application.port.team.SaveTeam
import github.com.hukuta94.tasks.core.application.usecase.UseCase
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.team.TaskId
import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.core.domain.team.TeamId

class CreateTaskUseCase(
    private val findTeam: FindTeamById,
    private val saveTeam: SaveTeam,
) : UseCase {
    operator fun invoke(
        teamId: TeamId,
        name: NotEmptyLimitedString,
        description: NotEmptyLimitedString,
    ): TaskId {
        val team = findTeam(teamId) ?: Team.new(teamId)
        val taskId = team.addTask(name, description)
        saveTeam(team)
        return taskId
    }
}
