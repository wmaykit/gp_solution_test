package by.gp_solution.gp_solution_test_task.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hotel Management Service API")
                        .version("1.0.0")
                        .description("This API provides endpoints for managing hotel data, performing complex searches, and retrieving statistical histogram data.")
                        .contact(new Contact()
                                .name("Developer Support")
                                .email("support@gp-solution.by")));
    }
}
