package github.com.hukuta94.tasks.core.domain

import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.core.domain.team.TeamId

fun teamId() = TeamId.new()

fun team(
    id: TeamId = teamId()
) = Team.new(
    id = id,
)

fun teamWithTasks(count: Int) = team().apply {
    repeat(count) {
        addTask(
            name = notEmptyLimitedString("Task $it"),
            description = notEmptyLimitedString("Description $it"),
        )
    }
}
