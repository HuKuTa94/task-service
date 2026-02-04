@file:Suppress("TooManyFunctions", "Reason: Configuration class")

package github.com.hukuta94.tasks.configuration.infrastructure.presistence.postgresql

import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.common.VersionResultSetExtractor
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresFindTaskById
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresFindTeamById
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresFindTeamByTaskId
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresGetTaskByIdQuery
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresGetTasksByTeamIdQuery
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresSaveTeam
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresUpdateTaskNameDescription
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.TaskRowMapper
import liquibase.integration.spring.SpringLiquibase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.jdbc.datasource.DataSourceTransactionManager
import org.springframework.transaction.support.TransactionTemplate
import javax.sql.DataSource

@Configuration
open class PostgresqlConfiguration {
    @Bean
    open fun liquibase(dataSource: DataSource) = SpringLiquibase().apply {
        changeLog = "classpath:db/changelog/db.changelog-master.yaml"
        setDataSource(dataSource)
        setLiquibaseSchema("public")
    }

    @Bean
    open fun transactionTemplate(dataSource: DataSource) = TransactionTemplate(
        DataSourceTransactionManager(dataSource)
    )

    @Bean
    open fun taskRm() = TaskRowMapper()

    @Bean
    open fun versionRse() = VersionResultSetExtractor()

    @Bean
    open fun saveTeam(
        jdbcTemplate: NamedParameterJdbcTemplate,
        transactionTemplate: TransactionTemplate,
    ) = PostgresSaveTeam(
        jdbcTemplate = jdbcTemplate,
        transactionTemplate = transactionTemplate
    )

    @Bean
    open fun findTeamById(
        jdbcTemplate: NamedParameterJdbcTemplate,
        versionRse: VersionResultSetExtractor,
        taskRm: TaskRowMapper,
    ) = PostgresFindTeamById(
        taskRm = taskRm,
        versionRse = versionRse,
        jdbcTemplate = jdbcTemplate,
    )

    @Bean
    open fun findTeamByTaskId(
        jdbcTemplate: NamedParameterJdbcTemplate,
        versionRse: VersionResultSetExtractor,
        taskRm: TaskRowMapper,
    ) = PostgresFindTeamByTaskId(
        taskRm = taskRm,
        jdbcTemplate = jdbcTemplate,
    )

    @Bean
    open fun findTaskById(
        jdbcTemplate: NamedParameterJdbcTemplate,
        taskRm: TaskRowMapper,
    ) = PostgresFindTaskById(
        taskRm = taskRm,
        jdbcTemplate = jdbcTemplate,
    )

    @Bean
    open fun updateTaskNameDescription(
        jdbcTemplate: NamedParameterJdbcTemplate,
    ) = PostgresUpdateTaskNameDescription(
        jdbcTemplate = jdbcTemplate,
    )

    @Bean
    open fun getTaskByIdQuery(
        jdbcTemplate: NamedParameterJdbcTemplate,
    ) = PostgresGetTaskByIdQuery(
        jdbcTemplate = jdbcTemplate,
    )

    @Bean
    open fun getTasksByTeamIdQuery(
        jdbcTemplate: NamedParameterJdbcTemplate,
    ) = PostgresGetTasksByTeamIdQuery(
        jdbcTemplate = jdbcTemplate,
    )
}
