package github.com.hukuta94.tasks.core.domain.common

import github.com.hukuta94.tasks.core.domain.ValueObject

@JvmInline
value class Version(
    val value: Long,
) : ValueObject {
    fun next() = Version(value + 1)

    fun previous() = Version(value - 1)

    companion object {
        private val NEW = Version(0L)

        fun from(value: Long) = Version(value)

        fun new() = NEW
    }
}
