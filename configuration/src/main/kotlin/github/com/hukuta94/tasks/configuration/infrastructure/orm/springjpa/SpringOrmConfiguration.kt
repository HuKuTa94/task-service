//package github.com.hukuta94.tasks.configuration.infrastructure.orm.springjpa
//
//import github.com.hukuta94.tasks.core.application.port.repository.UnitOfWorkPort
//import github.com.hukuta94.tasks.infrastructure.orm.spring.repository.SpringJpaUnitOfWorkAdapter
//import org.springframework.boot.autoconfigure.domain.EntityScan
//import org.springframework.context.annotation.Bean
//import org.springframework.context.annotation.Configuration
//import org.springframework.data.jpa.repository.config.EnableJpaRepositories
//import org.springframework.scheduling.annotation.EnableScheduling
//
//@Configuration
//@EnableScheduling
//@EntityScan(
//    basePackages = [
//        "github.com.hukuta94.tasks.infrastructure.orm.spring.model.entity"
//    ]
//)
//@EnableJpaRepositories(
//    basePackages = [
//        "github.com.hukuta94.tasks.infrastructure.orm.spring.repository"
//    ]
//)
//open class SpringOrmConfiguration {
//
//    @Bean
//    open fun springJpaUnitOfWork(): UnitOfWorkPort = SpringJpaUnitOfWorkAdapter()
//}
