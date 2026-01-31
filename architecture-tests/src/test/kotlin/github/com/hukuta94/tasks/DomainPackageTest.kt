package github.com.hukuta94.tasks

import com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses
import github.com.hukuta94.tasks.core.domain.DomainEvent
import github.com.hukuta94.tasks.core.domain.ValueObject
import github.com.hukuta94.tasks.core.domain.AggregateRoot
//import github.com.hukuta94.tasks.core.domain.rule.BusinessRule
import io.kotest.core.spec.style.StringSpec

class DomainPackageTest : StringSpec({

    "domain aggregate package can contain only aggregates, events and value objects" {
        DOMAIN_AGGREGATE_PACKAGE onlyContains classes(
            AggregateRoot::class,
            DomainEvent::class,
            ValueObject::class,
        )
    }

    "domain common package can contain only value objects" {
        DOMAIN_COMMON_PACKAGE onlyContains ValueObject::class
    }

//    "domain business rule package can contain only domain business rules" {
//        DOMAIN_BUSINESS_RULE_PACKAGE onlyContains BusinessRule::class
//    }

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
