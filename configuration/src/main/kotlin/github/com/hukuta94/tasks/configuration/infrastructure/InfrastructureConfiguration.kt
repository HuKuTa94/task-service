package github.com.hukuta94.tasks.configuration.infrastructure

import github.com.hukuta94.tasks.configuration.infrastructure.presistence.postgresql.PostgresqlConfiguration
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import

@Configuration
@Import(
    PostgresqlConfiguration::class,
)
open class InfrastructureConfiguration
