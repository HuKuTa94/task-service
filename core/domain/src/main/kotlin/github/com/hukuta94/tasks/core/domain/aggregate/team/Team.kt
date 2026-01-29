package github.com.hukuta94.tasks.core.domain.aggregate.team

import github.com.hukuta94.tasks.core.domain.aggregate.Aggregate
import java.util.UUID

class Team private constructor(
    override val id: UUID, // TODO добавить свой VO
    val name: String, // TODO добавить свой VO
) : Aggregate<UUID>() {

    companion object {
        fun new(
            id : UUID,
            name: String,
        ) = Team(id, name)
    }
}