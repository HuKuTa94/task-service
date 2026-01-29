package github.com.hukuta94.tasks.configuration.api

import github.com.hukuta94.tasks.configuration.api.http.RestControllerConfiguration
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import

@Configuration
@Import(
    RestControllerConfiguration::class,
)
open class ApiConfiguration
