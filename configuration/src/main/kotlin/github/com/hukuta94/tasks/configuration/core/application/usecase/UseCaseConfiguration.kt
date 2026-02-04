package github.com.hukuta94.tasks.configuration.core.application.usecase

import github.com.hukuta94.tasks.core.application.port.team.FindTaskById
import github.com.hukuta94.tasks.core.application.port.team.FindTeamById
import github.com.hukuta94.tasks.core.application.port.team.FindTeamByTaskId
import github.com.hukuta94.tasks.core.application.port.team.SaveTeam
import github.com.hukuta94.tasks.core.application.port.team.UpdateTaskNameDescription
import github.com.hukuta94.tasks.core.application.usecase.team.CreateTaskUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.RemoveTaskUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskNameDescriptionUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskPriorityUseCase
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
open class UseCaseConfiguration @Autowired constructor(
    private val saveTeam: SaveTeam,
    private val findTaskById: FindTaskById,
    private val findTeamById: FindTeamById,
    private val findTeamByTaskId: FindTeamByTaskId,
    private val updateTaskNameDescription: UpdateTaskNameDescription,
) {
    @Bean
    open fun createTaskUseCase() = CreateTaskUseCase(findTeamById, saveTeam)

    @Bean
    open fun removeTaskUseCase() = RemoveTaskUseCase(findTeamByTaskId, saveTeam)

    @Bean
    open fun updateTaskNameDescriptionUseCase() = UpdateTaskNameDescriptionUseCase(
        findTaskById,
        updateTaskNameDescription,
    )

    @Bean
    open fun updateTaskPriorityUseCase() = UpdateTaskPriorityUseCase(findTeamByTaskId, saveTeam)
}
