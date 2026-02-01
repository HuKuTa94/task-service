package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.Task

fun interface UpdateTaskNameDescription {
    operator fun invoke(task: Task)
}
