package com.adithya.joblisting;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition
public class JoblistingApplication {
    public static void main(String[] args) {
        SpringApplication.run(JoblistingApplication.class, args);
    }
}