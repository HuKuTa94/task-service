package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.core.domain.team.TeamId

fun interface FindTeamById {
    operator fun invoke(teamId: TeamId): Team?
}
