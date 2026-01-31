package github.com.hukuta94.tasks.core.domain

import arrow.core.getOrElse
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.team.Priority
import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TaskId

fun taskId() = TaskId.new()

fun priority(value: Int) = Priority.from(value).getOrElse {
    error("Invalid priority value: \"$value\"; error: $it")
}

fun minPriority() = Priority.MIN

fun task(
    id: TaskId = taskId(),
    name: NotEmptyLimitedString = notEmptyLimitedString("Task test name"),
    description: NotEmptyLimitedString = notEmptyLimitedString("Task test description"),
    priority: Priority = minPriority(),
) = Task(
    id = id,
    name = name,
    description = description,
    priority = priority,
)
