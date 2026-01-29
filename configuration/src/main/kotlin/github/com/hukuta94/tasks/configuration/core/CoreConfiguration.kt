package github.com.hukuta94.tasks.configuration.core

import github.com.hukuta94.tasks.configuration.core.application.usecase.UseCaseConfiguration
import github.com.hukuta94.tasks.configuration.core.domain.DomainServiceConfiguration
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import

@Configuration
@Import(
    UseCaseConfiguration::class,
    DomainServiceConfiguration::class,
)
open class CoreConfiguration
