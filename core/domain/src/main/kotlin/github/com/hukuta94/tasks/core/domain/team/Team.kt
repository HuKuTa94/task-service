package github.com.hukuta94.tasks.core.domain.team

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure
import github.com.hukuta94.tasks.core.domain.AggregateRoot
import github.com.hukuta94.tasks.core.domain.DomainError
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.common.Version

class Team(
    id: TeamId,
    version: Version,
    private val _tasks: MutableList<Task> = mutableListOf(),
) : AggregateRoot<TeamId>(id, version) {

    init {
        if (_tasks.isNotEmpty()) {
            _tasks.sortBy { it.priority.value }
        }
    }

    val tasks: List<Task>
        get() = _tasks.toList()

    fun addTask(
        name: NotEmptyLimitedString,
        description: NotEmptyLimitedString,
    ): TaskId {
        val task = Task(
            id = TaskId.new(),
            name = name,
            description = description,
            priority = Priority(_tasks.size + 1),
        )
        _tasks.add(task)

        changeVersion()

        return task.id
    }

    fun removeTask(taskId: TaskId): Either<RemoveTaskError, Unit> = either {
        val index = _tasks.indexOfFirst { it.id == taskId }
        ensure(index >= 0) {
            RemoveTaskError.TaskNotFound
        }

        _tasks.removeAt(index)
        normalizePriorities()

        changeVersion()
    }

    fun updateTaskPriority(
        taskId: TaskId,
        priority: Priority,
    ): Either<UpdateTaskPriorityError, Unit> = either {
        ensure(priority <= _tasks.size) {
            UpdateTaskPriorityError.PriorityIsOutOfBound
        }

        val oldIndex = _tasks.indexOfFirst { it.id == taskId }
        ensure(oldIndex >= 0) {
            UpdateTaskPriorityError.TaskNotFound
        }

        val task = _tasks.removeAt(oldIndex)

        val newIndex = priority.value - 1
        _tasks.add(newIndex, task)

        normalizePriorities()

        changeVersion()
    }

    private fun normalizePriorities() {
        for (i in _tasks.indices) {
            _tasks[i].priority = Priority(i + 1)
        }
    }

    companion object {
        fun new(id: TeamId) = Team(id, Version.new())
    }
}

sealed interface RemoveTaskError : DomainError {
    object TaskNotFound : RemoveTaskError
}

sealed interface UpdateTaskPriorityError : DomainError {
    object PriorityIsOutOfBound : UpdateTaskPriorityError
    object TaskNotFound : UpdateTaskPriorityError
}
