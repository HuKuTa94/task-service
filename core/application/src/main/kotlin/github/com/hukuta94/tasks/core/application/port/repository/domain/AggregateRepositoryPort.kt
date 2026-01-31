package github.com.hukuta94.tasks.core.application.port.repository.domain

import github.com.hukuta94.tasks.core.domain.AggregateRoot
import github.com.hukuta94.tasks.core.domain.ValueObject

interface AggregateRepositoryPort<AGGREGATE : AggregateRoot<ID>, ID : ValueObject> {

    fun add(aggregate: AGGREGATE)

    fun update(aggregate: AGGREGATE)

    fun update(aggregates: Collection<AGGREGATE>)

    fun getById(id: ID): AGGREGATE

    fun existsById(id: ID): Boolean
}
