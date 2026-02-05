package github.com.hukuta94.tasks.core.domain.team

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure
import github.com.hukuta94.tasks.core.domain.DomainError
import github.com.hukuta94.tasks.core.domain.ValueObject

// Internal constructor is used only by Team aggregate; priority bounds are enforced at aggregate level.
@JvmInline
value class Priority internal constructor(
    val value: Int,
) : ValueObject {

    operator fun compareTo(other: Int) = value.compareTo(other)

    operator fun compareTo(other: Priority) = value.compareTo(other.value)

    companion object {
        private const val MIN_PRIORITY_VALUE = 1

        val MIN = Priority(MIN_PRIORITY_VALUE)

        fun from(value: Int): Either<PriorityError, Priority> = either {
            ensure(value >= 1) {
                PriorityError.ZeroOrNegativeValue
            }
            Priority(value)
        }
    }
}

sealed interface PriorityError : DomainError {
    object ZeroOrNegativeValue : PriorityError
}
