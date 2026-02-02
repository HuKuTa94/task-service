package github.com.hukuta94.tasks.api.http

import arrow.core.Either
import arrow.core.toEitherNel
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.team.Priority
import github.com.hukuta94.tasks.core.domain.team.PriorityError

fun NotEmptyLimitedString.Companion.validated(field: String, value: String) =
    NotEmptyLimitedString.Companion.from(value).mapLeft {
        ValidationError(field, "Must be not empty and not too long")
    }.toEitherNel()

fun NotEmptyLimitedString.Companion.validatedOptional(
    field: String,
    value: String?
) = when (value) {
        null -> Either.Right(null)
        else -> from(value).mapLeft { ValidationError(field, "Must be not empty and not too long") }
    }.toEitherNel()

fun Priority.Companion.validated(field: String, value: Int) =
    Priority.Companion.from(value).mapLeft { domainError ->
        ValidationError(
            field = field,
            message = when (domainError) {
                PriorityError.ZeroOrNegativeValue -> "Must be positive and greater than zero"
            },
        )
    }.toEitherNel()
