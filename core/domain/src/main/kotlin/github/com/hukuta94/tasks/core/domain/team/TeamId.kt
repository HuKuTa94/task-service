package github.com.hukuta94.tasks.core.domain.team

import github.com.hukuta94.tasks.core.domain.ValueObject
import java.util.UUID

@JvmInline
value class TeamId private constructor(
    val value: UUID,
): ValueObject {
    companion object {
        fun new() = TeamId(value = UUID.randomUUID())
    }
}
