package github.com.hukuta94.tasks.core.application.query.team

import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TaskId

fun interface GetTaskById {
    operator fun invoke(taskId: TaskId): Task?
}
