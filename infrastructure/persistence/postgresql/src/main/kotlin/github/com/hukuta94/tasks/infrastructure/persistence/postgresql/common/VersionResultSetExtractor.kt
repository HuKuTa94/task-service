package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.common

import github.com.hukuta94.tasks.core.domain.common.Version
import org.springframework.jdbc.core.ResultSetExtractor
import java.sql.ResultSet

class VersionResultSetExtractor : ResultSetExtractor<Version> {
    override fun extractData(rs: ResultSet): Version? {
        return if (rs.next()) {
            Version(rs.getLong("version"))
        } else {
            null
        }
    }
}
