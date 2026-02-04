package github.com.hukuta94.tasks.configuration

import github.com.hukuta94.tasks.configuration.api.ApiConfiguration
import github.com.hukuta94.tasks.configuration.core.CoreConfiguration
import github.com.hukuta94.tasks.configuration.infrastructure.InfrastructureConfiguration
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import

@SpringBootApplication
@Configuration
@Import(
    ApiConfiguration::class,
    CoreConfiguration::class,
    InfrastructureConfiguration::class,
)
open class TasksApplicationConfiguration
