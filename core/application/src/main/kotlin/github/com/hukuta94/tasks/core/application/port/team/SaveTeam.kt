package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.Team

fun interface SaveTeam {
    operator fun invoke(team: Team)
}
