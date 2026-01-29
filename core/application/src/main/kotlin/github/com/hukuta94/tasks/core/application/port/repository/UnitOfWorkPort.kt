package github.com.hukuta94.tasks.core.application.port.repository

interface UnitOfWorkPort {

    fun executeInTransaction(action: () -> Unit)
}
