package com.aamraj.mango;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * Main Spring Boot Application for Aamraj Mango Delivery Platform
 * 
 * This application serves as the backend for:
 * - Customer ordering system
 * - Hub admin management
 * - Delivery partner tracking
 * - Super admin oversight
 * - Communication and support
 */
@SpringBootApplication
public class AamrajMangoApplication extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(AamrajMangoApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(AamrajMangoApplication.class, args);
    }
}