// src/main/java/com/bdqn/config/OpenApiConfig.java
package com.bdqn.config;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("团建管理接口文档")
                .description("团建管理接口文档")
                .version("v1.0.0")
                .contact(new Contact()
                    .name("cz")
                    .email("12333@itcast.cn")
                    .url("https://www.1111.cn")
                )
            );
    }
}