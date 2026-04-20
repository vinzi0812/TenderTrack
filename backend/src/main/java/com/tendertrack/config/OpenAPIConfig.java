package com.tendertrack.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(Arrays.asList(
                        new Server()
                                .url("http://localhost:8081")
                                .description("Local Development Server"),
                        new Server()
                                .url("http://localhost:8080")
                                .description("Production Server")
                ))
                .info(new Info()
                        .title("TenderTrack Backend API")
                        .description("REST API for TenderTrack - Tender Management System. " +
                                "Manage tenders and tender items with comprehensive CRUD operations, " +
                                "search, filter, and sorting capabilities.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("TenderTrack Team")
                                .email("support@tendertrack.com")
                                .url("https://tendertrack.com"))
                        .license(new License()
                                .name("Proprietary")
                                .url("https://tendertrack.com/license")));
    }
}

