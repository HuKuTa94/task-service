package github.com.hukuta94.tasks.infrastructure.orm.spring.repository

import github.com.hukuta94.tasks.core.application.port.repository.UnitOfWorkPort
import org.springframework.transaction.annotation.Transactional

open class SpringJpaUnitOfWorkAdapter : UnitOfWorkPort {

    @Transactional
    override fun executeInTransaction(action: () -> Unit) {
        action.invoke()
    }
}
