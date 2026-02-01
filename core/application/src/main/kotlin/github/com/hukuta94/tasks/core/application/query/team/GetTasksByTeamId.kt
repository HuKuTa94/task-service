package github.com.hukuta94.tasks.core.application.query.team

import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TeamId

fun interface GetTasksByTeamId {
    operator fun invoke(teamId: TeamId): List<Task>
}
