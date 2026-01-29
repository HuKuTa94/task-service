package github.com.hukuta94.tasks.configuration

import github.com.hukuta94.tasks.configuration.api.ApiConfiguration
import github.com.hukuta94.tasks.configuration.core.CoreConfiguration
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
import org.springframework.boot.autoconfigure.liquibase.LiquibaseAutoConfiguration
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import

@SpringBootApplication(
    exclude = [
        DataSourceAutoConfiguration::class,
        HibernateJpaAutoConfiguration::class,
        LiquibaseAutoConfiguration::class
    ]
)
@Configuration
//@EnableAutoConfiguration
@Import(
    ApiConfiguration::class,
    CoreConfiguration::class,
//    InfrastructureConfiguration::class,
)
open class TasksApplicationConfiguration
