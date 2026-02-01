package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TaskId

fun interface FindTaskById {
    operator fun invoke(taskId: TaskId): Task?
}