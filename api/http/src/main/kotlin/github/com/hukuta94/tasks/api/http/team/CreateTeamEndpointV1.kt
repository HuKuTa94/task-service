package github.com.hukuta94.tasks.api.http.team

import github.com.hukuta94.tasks.api.http.API_V1_TEAMS
import github.com.hukuta94.tasks.api.http.TEAMS
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class CreateTeamEndpointV1() {

    @Operation(
        summary = "Create a new team",
        tags = [TEAMS],
        operationId = "createTeam"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "201",
                description = "Team was created successfully",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = Schema(implementation = CreateTeamResponse::class)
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
                responseCode = "422",
                description = "Business error",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = Schema(implementation = CreateTeamErrorResponse::class)
                    ),
                ],
            ),
        ]
    )
    @PostMapping(API_V1_TEAMS)
    fun invoke(@RequestBody request: CreateTeamRequest) = CreateTeamResponse(teamId = UUID.randomUUID())
}

data class CreateTeamRequest(
    @Schema(
        requiredMode = Schema.RequiredMode.REQUIRED,
        description = "External id of the team"
    ) val externalId: String,
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "Name") val name: String,
)

data class CreateTeamResponse(
    @Schema(description = "Team id") val teamId: UUID
)

data class CreateTeamErrorResponse(val error: CreateTeamRestError)

//private fun CreateTeamUseCaseError.toRestError() = when (this) {
//    CreateTeamUseCaseError.AlreadyExist ->
//        restBusinessError(CreateTeamErrorResponse(CreateTeamRestError.ALREADY_EXISTS))
//}
//
//private fun TeamId.toResponse() =
//    ok(CreateTaskResponse(this.value.javaUUID))

enum class CreateTeamRestError {
    ALREADY_EXISTS
}
