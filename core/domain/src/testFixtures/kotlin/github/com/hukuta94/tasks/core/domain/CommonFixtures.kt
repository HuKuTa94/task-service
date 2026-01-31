package github.com.hukuta94.tasks.core.domain

import arrow.core.getOrElse
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString

fun notEmptyLimitedString(
    value: String = "Not empty string",
) = NotEmptyLimitedString.from(value).getOrElse {
        error("Invalid string value: \"$value\"; error: $it")
    }
