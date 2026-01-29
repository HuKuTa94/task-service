package github.com.hukuta94.tasks.core.domain.aggregate.task

import github.com.hukuta94.tasks.core.domain.aggregate.Aggregate
import java.util.UUID

class Task private constructor(
    override val id: UUID, // TODO добавить свой VO
    val priority: Int, // TODO Значения priority могут быть только в диапазоне от 1 до N, где N это кол-во задач в рамках команды -> VO
    val teamId: UUID, // TODO добавить свой VO
) : Aggregate<UUID>() {

    lateinit var name: String // TODO добавить свой VO
        private set

    lateinit var description: String // TODO добавить свой VO
        private set

    // TODO При обновлении можно обновить только поля name и description.
    fun update(
        name: String? = null,
        description: String? = null,
    ) {
        if (name == null && description == null) {
            return
        }

        name?.let { this.name = it }
        description?.let { this.description = it }
    }

    companion object {
        fun new(
            id : UUID,
            name: String,
            description: String,
            priority: Int, // TODO При создании полю priority должно автоматически присваиваться значение, как max(среди всех существующих в рамках команды) + 1, или 1 если это первая запись.
            teamId : UUID,
        ) = Task(id, priority, teamId).apply {
            this.name = name
            this.description = description
        }
    }
}