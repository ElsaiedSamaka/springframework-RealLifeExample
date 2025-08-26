package com.laurentiuspilca.springframeworke10.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

/**
 * Configuration class for defining custom Spring beans.
 * 
 * @Configuration annotation marks this class as a source of bean definitions.
 */
@Configuration
public class ProjectConfig {

    /**
     * Creates a JdbcTemplate bean for database operations.
     * JdbcTemplate simplifies JDBC operations and handles resource management.
     * 
     * @param dataSource - DataSource bean automatically configured by Spring Boot
     *                   based on application.properties database settings
     * @return JdbcTemplate instance for executing SQL queries
     */
    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
