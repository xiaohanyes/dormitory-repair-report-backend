package com.xiaoh.dormitoryrepairreportbackend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Knife4j 配置
 */
@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("宿舍维修报修平台API文档")
                        .version("1.0.0")
                        .description("宿舍维修报修平台后端接口文档")
                        .contact(new Contact()
                                .name("xiaoh")
                                .email("xiaoh@example.com")));
    }
}
