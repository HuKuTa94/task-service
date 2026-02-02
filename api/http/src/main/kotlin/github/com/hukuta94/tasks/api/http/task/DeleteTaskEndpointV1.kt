package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASK_BY_ID
import github.com.hukuta94.tasks.api.http.TASKS
import github.com.hukuta94.tasks.api.http.notFound
import github.com.hukuta94.tasks.api.http.ok
import github.com.hukuta94.tasks.api.http.toDomainTaskId
import github.com.hukuta94.tasks.core.application.usecase.team.RemoveTaskUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.RemoveTaskUseCaseError
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class DeleteTaskEndpointV1(
    private val useCase: RemoveTaskUseCase,
) {
    @Operation(
        summary = "Delete a new task",
        tags = [TASKS],
        operationId = "DeleteTask"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Task was deleted successfully",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                    ),
                ],
            ),
            ApiResponse(
                responseCode = "400",
                description = "Bad request",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE
                    ),
                ],
            ),
            ApiResponse(
                responseCode = "404",
                description = "Not found",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE
                    ),
                ],
            ),
        ]
    )
    @DeleteMapping(API_V1_TASK_BY_ID)
    fun invoke(@PathVariable taskId: UUID): ResponseEntity<*> =
        useCase(taskId.toDomainTaskId()).fold(
            ifLeft = { error -> error
                when (error) {
                    RemoveTaskUseCaseError.TeamNotFound,
                    RemoveTaskUseCaseError.TaskNotFound -> notFound()
                }
            },
            ifRight = { ok() }
        )
}
