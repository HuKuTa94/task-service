package github.com.hukuta94.tasks.infrastructure.orm.spring.repository.domain

import github.com.hukuta94.tasks.infrastructure.orm.spring.model.entity.TeamJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface TeamJpaRepository : JpaRepository<TeamJpaEntity, UUID>
