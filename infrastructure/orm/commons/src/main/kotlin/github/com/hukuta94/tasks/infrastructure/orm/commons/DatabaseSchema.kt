package github.com.hukuta94.tasks.infrastructure.orm.commons

object Teams {
    const val TABLE_NAME = "teams"

    object Column {
        const val ID = "id"
        const val NAME = "name"
    }
}

object Tasks {
    const val TABLE_NAME = "tasks"

    object Column {
        const val ID = "id"
        const val NAME = "name"
        const val TEAM_ID = "team_id"
        const val PRIORITY = "priority"
        const val DESCRIPTION = "description"
    }
}
