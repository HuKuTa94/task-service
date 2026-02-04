@file:Suppress("TooManyFunctions", "Reason: configuration class")

package github.com.hukuta94.tasks.infrastructure.persistence.postgresql

import github.com.hukuta94.tasks.core.application.port.team.FindTaskById
import github.com.hukuta94.tasks.core.application.port.team.FindTeamById
import github.com.hukuta94.tasks.core.application.port.team.SaveTeam
import github.com.hukuta94.tasks.core.application.port.team.UpdateTaskNameDescription
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.common.VersionResultSetExtractor
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresFindTaskById
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresFindTeamById
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresFindTeamByTaskId
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresGetTaskByIdQuery
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresGetTasksByTeamIdQuery
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresSaveTeam
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.PostgresUpdateTaskNameDescription
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team.TaskRowMapper
import javax.sql.DataSource
import liquibase.integration.spring.SpringLiquibase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.jdbc.datasource.DataSourceTransactionManager
import org.springframework.jdbc.datasource.SingleConnectionDataSource
import org.springframework.transaction.support.TransactionTemplate
import org.testcontainers.containers.PostgreSQLContainer

@Configuration
open class TestConfiguration {

    @Bean
    open fun liquibase(dataSource: DataSource) = SpringLiquibase().apply {
        changeLog = "classpath:db/changelog/db.changelog-master.yaml"
        setDataSource(dataSource)
    }

    @Bean
    open fun dataSource(container: PostgreSQLContainer<Nothing>) =
        SingleConnectionDataSource(
            container.jdbcUrl,
            container.username,
            container.password,
            true
        )

    @Bean(initMethod = "start")
    open fun postgresqlContainer() = PostgreSQLContainer<Nothing>("postgres:18.1")

    @Bean
    open fun jdbcTemplate(dataSource: DataSource) = NamedParameterJdbcTemplate(dataSource)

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

    @Bean
    open fun postgresqlTestHelper(
        namedParameterJdbcTemplate: NamedParameterJdbcTemplate,
        saveTeam: SaveTeam,
        findTeamById: FindTeamById,
        findTaskById: FindTaskById,
        updateTaskNameDescription: UpdateTaskNameDescription,
    ) = PostgresqlTestContext(
        jdbcTemplate = namedParameterJdbcTemplate,
        saveTeam = saveTeam,
        findTeamById = findTeamById,
        findTaskById = findTaskById,
        updateTaskNameDescription = updateTaskNameDescription,
    )
}
