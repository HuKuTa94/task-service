package github.com.hukuta94.tasks.core.application.query.task

import github.com.hukuta94.tasks.core.application.query.Query
import github.com.hukuta94.tasks.core.domain.team.TeamId

fun interface GetTasksByTeamIdQuery : Query {
    operator fun invoke(teamId: TeamId): List<TaskResponse>
}
