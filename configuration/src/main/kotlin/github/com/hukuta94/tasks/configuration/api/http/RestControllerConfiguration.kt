package github.com.hukuta94.tasks.configuration.api.http

import github.com.hukuta94.tasks.api.http.IndexController
import github.com.hukuta94.tasks.api.http.task.ChangeTaskPriorityEndpointV1
import github.com.hukuta94.tasks.api.http.task.CreateTaskEndpointV1
import github.com.hukuta94.tasks.api.http.task.UpdateTaskNameDescriptionEndpointV1
import github.com.hukuta94.tasks.api.http.team.CreateTeamEndpointV1
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.EnableWebMvc

@EnableWebMvc
@Configuration
open class RestControllerConfiguration {
    @Bean
    open fun indexController() = IndexController()

    @Bean
    open fun createTeamEndpoint() = CreateTeamEndpointV1()

    @Bean
    open fun createTaskEndpoint() = CreateTaskEndpointV1()

    @Bean
    open fun updateTaskEndpoint() = UpdateTaskNameDescriptionEndpointV1()

    @Bean
    open fun changeTaskPriorityEndpoint() = ChangeTaskPriorityEndpointV1()
}
