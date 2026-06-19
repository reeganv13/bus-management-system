package com.busmanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    /**
     * Configures Swagger/OpenAPI metadata for generated API documentation.
     *
     * @return OpenAPI configuration used by Springdoc
     */
    @Bean
    public OpenAPI busManagementOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Bus Scheduling and Management System API")
                        .version("v1")
                        .description("REST APIs for the Bus Scheduling and Management System.")
                        .contact(new Contact()
                                .name("Bus Management Backend Team")))
                .servers(List.of(new Server()
                        .url("/")
                        .description("Default Server")));
    }
}
