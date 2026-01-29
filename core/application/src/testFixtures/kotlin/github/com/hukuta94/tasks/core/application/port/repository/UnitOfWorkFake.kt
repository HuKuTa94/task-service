package github.com.hukuta94.tasks.core.application.port.repository

class UnitOfWorkFake : UnitOfWorkPort {

    override fun executeInTransaction(action: () -> Unit) {
        action.invoke()
    }
}