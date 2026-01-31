package github.com.hukuta94.tasks.core.domain

import github.com.hukuta94.tasks.core.domain.common.Version

open class AggregateRoot<ID : ValueObject>(
    override val id: ID,
    private var _version: Version,
) : Entity<ID> {

    val version: Version
        get() = _version

    var changed = false
        private set

    protected fun changeVersion() {
        changed = true
        _version = _version.next()
    }

/*
In real systems aggregate root produces domain events when it is changed to notify other aggregates/microservices
For this test task it is not required and left for demo purposes.

    private val domainEvents: MutableList<DomainEvent> = mutableListOf()

    fun popDomainEvents(): List<DomainEvent> {
        val popEvents = domainEvents.toList()
        domainEvents.clear()
        return popEvents
    }

    fun raiseDomainEvent(domainEvent: DomainEvent) {
        domainEvents.add(domainEvent)
    }

 */
}
