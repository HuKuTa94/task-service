package github.com.hukuta94.tasks.configuration.api.http

import github.com.hukuta94.tasks.api.http.IndexController
import github.com.hukuta94.tasks.api.http.task.CreateTaskEndpointV1
import github.com.hukuta94.tasks.api.http.task.GetTaskByIdEndpointV1
import github.com.hukuta94.tasks.api.http.task.DeleteTaskEndpointV1
import github.com.hukuta94.tasks.api.http.task.GetTasksByTeamIdEndpointV1
import github.com.hukuta94.tasks.api.http.task.UpdateTaskNameDescriptionEndpointV1
import github.com.hukuta94.tasks.api.http.task.UpdateTaskPriorityEndpointV1
import github.com.hukuta94.tasks.core.application.query.task.GetTaskByIdQuery
import github.com.hukuta94.tasks.core.application.query.task.GetTasksByTeamIdQuery
import github.com.hukuta94.tasks.core.application.usecase.team.CreateTaskUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.RemoveTaskUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskNameDescriptionUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskPriorityUseCase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.EnableWebMvc

@EnableWebMvc
@Configuration
open class RestControllerConfiguration {
    @Bean
    open fun indexController() = IndexController()

    @Bean
    open fun createTaskEndpointV1(usecase: CreateTaskUseCase) = CreateTaskEndpointV1(usecase)

    @Bean
    open fun deleteTaskEndpointV1(usecase: RemoveTaskUseCase) = DeleteTaskEndpointV1(usecase)

    @Bean
    open fun updateTaskEndpointV1(usecase: UpdateTaskNameDescriptionUseCase) =
        UpdateTaskNameDescriptionEndpointV1(usecase)

    @Bean
    open fun updateTaskPriorityEndpointV1(usecase: UpdateTaskPriorityUseCase) =
        UpdateTaskPriorityEndpointV1(usecase)

    @Bean
    open fun getTaskByIdEndpointV1(query: GetTaskByIdQuery) = GetTaskByIdEndpointV1(query)

    @Bean
    open fun getTasksByTeamIdEndpointV1(query: GetTasksByTeamIdQuery) = GetTasksByTeamIdEndpointV1(query)
}
