package sg.edu.nus.iss.APIwalkthrough20261214.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
        .info(new Info()
        .title("Backend API")
        .version("v1.0.0")
        .description("Spring Boot REST API for Android Walkthrough 20261214"));
    }
}
