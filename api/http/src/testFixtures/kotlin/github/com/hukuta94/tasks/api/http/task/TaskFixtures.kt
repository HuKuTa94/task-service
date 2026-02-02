package github.com.hukuta94.tasks.api.http.task

import java.util.UUID

fun invalidCreateTaskRequest() = CreateTaskRequest(
    teamId = UUID.randomUUID(),
    name = "",
    description = "",
)

fun createTaskRequest() = CreateTaskRequest(
    teamId = UUID.randomUUID(),
    name = "Task name",
    description = "Task description",
)

fun updateTaskNameDescriptionRequest(
    name: String?,
    description: String?,
) = UpdateTaskNameDescriptionsRequest(
    name = name,
    description = description,
)

fun invalidUpdateTaskNameDescriptionRequest() = UpdateTaskNameDescriptionsRequest(
    name = "",
    description = "",
)

fun updateTaskPriorityRequest(priority: Int) = UpdateTaskPriorityRequest(priority)
