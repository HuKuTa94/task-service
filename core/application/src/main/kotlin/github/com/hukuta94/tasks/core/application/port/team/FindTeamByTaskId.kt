package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.TaskId
import github.com.hukuta94.tasks.core.domain.team.Team

fun interface FindTeamByTaskId {
    operator fun invoke(taskId: TaskId): Team?
}
