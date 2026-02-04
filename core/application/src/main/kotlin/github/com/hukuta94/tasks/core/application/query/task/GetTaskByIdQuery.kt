package github.com.hukuta94.tasks.core.application.query.task

import github.com.hukuta94.tasks.core.application.query.Query
import github.com.hukuta94.tasks.core.domain.team.TaskId

fun interface GetTaskByIdQuery : Query {
    operator fun invoke(taskId: TaskId): TaskResponse?
}
