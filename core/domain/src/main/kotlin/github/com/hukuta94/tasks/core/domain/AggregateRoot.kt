package github.com.hukuta94.tasks.core.domain

abstract class AggregateRoot<ID : ValueObject> : Entity<ID> {

    private val domainEvents: MutableList<DomainEvent> = mutableListOf()

    fun popDomainEvents(): List<DomainEvent> {
        val popEvents = domainEvents.toList()
        domainEvents.clear()
        return popEvents
    }

    fun raiseDomainEvent(domainEvent: DomainEvent) {
        domainEvents.add(domainEvent)
    }
}
