package com.janseva.janseva;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.janseva.janseva.repository")
public class JansevaApplication {
    public static void main(String[] args) {
        SpringApplication.run(JansevaApplication.class, args);
    }
}