package com.automata.automata_core.config;

import com.automata.automata_core.repository.base.BaseRepositoryImpl;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.automata.automata_core.repository",
        repositoryBaseClass = BaseRepositoryImpl.class
)

public class AppConfiguration {

}
