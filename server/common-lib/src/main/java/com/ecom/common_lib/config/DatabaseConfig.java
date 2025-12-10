package com.ecom.common_lib.config;

import com.ecom.common_lib.config.properties.DatabaseProperties;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.ecom.**.repository")
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
@EnableTransactionManagement
@RequiredArgsConstructor
@Slf4j
public class DatabaseConfig {

    private final DatabaseProperties databaseProperties;

    @PostConstruct
    public void logDatabaseConfig() {
        log.info("=== Database Configuration ===");
        log.info("Max Pool Size: {}", databaseProperties.getMaxPoolSize());
        log.info("Show SQL: {}", databaseProperties.isShowSql());
        log.info("DDL Auto: {}", databaseProperties.getDdlAuto());
        log.info("=============================");
    }
}
