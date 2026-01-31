package github.com.hukuta94.tasks.infrastructure.orm.spring.model.entity

import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TeamId
import github.com.hukuta94.tasks.infrastructure.orm.commons.Tasks
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID
import kotlin.apply
import kotlin.reflect.KClass

@Entity
@Table(name = Tasks.TABLE_NAME)
class TaskJpaEntity : JpaEntity<Task>() {

    override val domainAggregateClass: KClass<Task>
        get() = Task::class

    @Id
    @Column(name = Tasks.Column.ID)
    var id: UUID? = null

    @Column(name = Tasks.Column.NAME)
    var name: String? = null

    @Column(name = Tasks.Column.DESCRIPTION)
    var description: String? = null

    @Column(name = Tasks.Column.PRIORITY)
    var priority: Int? = null

    @Column(name = Tasks.Column.TEAM_ID)
    var teamId: UUID? = null

    companion object {
        fun fromDomain(domain: Task) = TaskJpaEntity().apply {
            id = domain.id.value
            name = domain.name.value
            description = domain.description.value
            priority = domain.priority.value
        }
    }
}
