package github.com.hukuta94.tasks.core.domain.common

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure
import github.com.hukuta94.tasks.core.domain.DomainError
import github.com.hukuta94.tasks.core.domain.ValueObject

@JvmInline
value class NotEmptyLimitedString private constructor(
    val value: String
) : ValueObject {

    companion object {
        private const val MIN_LENGTH = 1
        private const val MAX_LENGTH = 256

        fun from(value: String): Either<StringValueError, NotEmptyLimitedString> = either {
            val string = value.trim()
            ensure(string.length >= MIN_LENGTH) {
                StringValueError.EmptyString
            }
            ensure(string.length <= MAX_LENGTH) {
                StringValueError.TooLongString
            }
            NotEmptyLimitedString(string)
        }
    }
}

sealed interface StringValueError : DomainError {
    object EmptyString : StringValueError
    object TooLongString : StringValueError
}
