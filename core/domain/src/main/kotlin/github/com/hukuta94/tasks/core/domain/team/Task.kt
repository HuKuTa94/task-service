package github.com.hukuta94.tasks.core.domain.team

import github.com.hukuta94.tasks.core.domain.Entity
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString

class Task(
    override val id: TaskId,
    name: NotEmptyLimitedString,
    description: NotEmptyLimitedString,
    priority: Priority,
) : Entity<TaskId> {

    var name: NotEmptyLimitedString
        private set

    var description: NotEmptyLimitedString
        private set

    var priority: Priority
        // Only aggregate Team can change the priority of the task to guarantee correctness of the invariants
        internal set

    init {
        this.name = name
        this.description = description
        this.priority = priority
    }

    fun update(
        name: NotEmptyLimitedString? = null,
        description: NotEmptyLimitedString? = null,
    ) {
        name?.let { this.name = it }
        description?.let { this.description = it }
    }
}
