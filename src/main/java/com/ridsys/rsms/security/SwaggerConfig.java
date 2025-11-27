package com.ridsys.rsms.security;


import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig implements WebMvcConfigurer{
	
	 @Bean
	 public GroupedOpenApi api() {
	 return GroupedOpenApi.builder()
	 .group("v1")
	 .pathsToMatch("/api/**")
	 .build();
	 }
	
	@Bean
	public OpenAPI customOpenAPI() {
		
//		return new OpenAPI()
//				.info(new Info().title("RSMS AUTHENTICATION SERVICE"))				
//				.addSecurityItem(new SecurityRequirement().addList("TestingSecurityScheme"))
//				.components(new Components().addSecuritySchemes("TestingSecurityScheme", new SecurityScheme()
//						.name("TestingSecurityScheme").type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT")));
		
		
		final String securitySchemeName = "BearerAuth";

        return new OpenAPI()
            .info(new Info()
                .title("RSMS Authentication Service")
                .description("API documentation for the RSMS authentication microservice.")
                .version("6.9.31"))
            .addSecurityItem(new SecurityRequirement()
                .addList(securitySchemeName))
            .components(new Components()
                .addSecuritySchemes(securitySchemeName,
                    new SecurityScheme()
                        .name("Authorization")
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")));
    }
		
		
	
}
