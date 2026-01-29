package github.com.hukuta94.tasks.infrastructure.orm.spring.model.entity

import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.infrastructure.orm.commons.Teams
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID
import kotlin.apply
import kotlin.reflect.KClass

@Entity
@Table(name = Teams.TABLE_NAME)
class TeamJpaEntity : JpaEntity<Team>() {

    override val domainAggregateClass: KClass<Team>
        get() = Team::class

    @Id
    @Column(name = Teams.Column.ID)
    var id: UUID? = null

    @Column(name = Teams.Column.NAME)
    var name: String? = null

    companion object {
        fun fromDomain(domain: Team) = TeamJpaEntity().apply {
            id = domain.id
            name = domain.name
        }
    }
}
