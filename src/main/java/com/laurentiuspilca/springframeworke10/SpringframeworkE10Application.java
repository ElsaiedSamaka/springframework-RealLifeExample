package com.laurentiuspilca.springframeworke10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class.
 * 
 * @SpringBootApplication annotation enables:
 *                        - @Configuration: Allows the class to define beans
 *                        - @EnableAutoConfiguration: Enables auto-configuration
 *                        based on classpath
 *                        - @ComponentScan: Enables component scanning for the
 *                        current package and sub-packages
 */
@SpringBootApplication
public class SpringframeworkE10Application {

    /**
     * Main method that starts the Spring Boot application.
     * SpringApplication.run() bootstraps the application, starting the Spring
     * context
     * and embedded web server (Tomcat by default).
     */
    public static void main(String[] args) {
        SpringApplication.run(SpringframeworkE10Application.class, args);
    }

}
