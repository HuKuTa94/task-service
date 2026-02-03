package github.com.hukuta94.tasks.infrastructure.persistence.postgresql

class OptimisticLockException(
    override val message: String? = null,
    cause: Throwable? = null,
) : RuntimeException(message, cause)