package github.com.hukuta94.tasks.api.http

const val PUBLIC_API_V1 = "/api/public/v1"
const val API_V1_TEAMS = "$PUBLIC_API_V1/teams"
const val API_V1_TASKS = "$PUBLIC_API_V1/tasks"
const val API_V1_PUT_TASKS_UPDATE_NAME_DESCRIPTION = "$PUBLIC_API_V1/tasks/{taskId}?name={name}?description={description}"
const val API_V1_PUT_TASKS_CHANGE_PRIORITY = "$PUBLIC_API_V1/tasks/{taskId}?priority={priority}"
