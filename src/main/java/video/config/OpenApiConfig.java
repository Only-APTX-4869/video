package video.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * &#064;Description:TODO
 * &#064;Author:Administrator
 * &#064;Create  2025/7/28
 */
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Spring Boot 3 API 文档")
                        .version("1.0")
                        .description("Knife4j 增强文档"));
    }
}