package github.com.hukuta94.tasks

import com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses
import github.com.hukuta94.tasks.core.domain.DomainEvent
import github.com.hukuta94.tasks.core.domain.ValueObject
import github.com.hukuta94.tasks.core.domain.AggregateRoot
import github.com.hukuta94.tasks.core.domain.DomainError
import github.com.hukuta94.tasks.core.domain.Entity
import io.kotest.core.spec.style.StringSpec

class DomainPackageTest : StringSpec({

    "domain package can contain only aggregates, entities, events and value objects" {
        DOMAIN_LAYER_PACKAGE onlyContains classes(
            AggregateRoot::class,
            Entity::class,
            ValueObject::class,
            DomainEvent::class,
            DomainError::class,
        )
    }

    "domain common package can contain only value objects" {
        DOMAIN_COMMON_PACKAGE onlyContains classes(
            ValueObject::class,
            DomainError::class,
        )
    }

    "domain classes can not depend on classes that outside of the domain layer package" {
        noClasses()
            .that()
            .resideInAnyPackage(DOMAIN_LAYER_PACKAGE)
            .should()
            .dependOnClassesThat()
            .resideOutsideOfPackages(
                DOMAIN_LAYER_PACKAGE,
                *DOMAIN_ALLOWED_OUTSIDE_PACKAGES,
            )
            .check(DOMAIN_LAYER_PACKAGE.classes())
    }
})
