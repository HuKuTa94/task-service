package github.com.hukuta94.tasks.api.http

const val PUBLIC_API_V1 = "/api/public/v1"

const val API_V1_TASKS = "$PUBLIC_API_V1/tasks"
const val API_V1_TASK_BY_ID = "$API_V1_TASKS/{taskId}"
const val API_V1_TASK_UPDATE_PRIORITY = "$API_V1_TASKS/{taskId}/priority"

const val API_V1_TEAMS = "$PUBLIC_API_V1/teams"
const val API_V1_TASKS_BY_TEAM_ID = "$API_V1_TEAMS/{teamId}/tasks"
