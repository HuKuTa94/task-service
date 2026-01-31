package github.com.hukuta94.tasks.core.domain

interface Entity<ID : ValueObject> {
    val id: ID
}
