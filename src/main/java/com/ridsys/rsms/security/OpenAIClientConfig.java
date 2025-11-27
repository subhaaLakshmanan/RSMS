package com.ridsys.rsms.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.RequestInterceptor;

@Configuration
public class OpenAIClientConfig {
	
	@Value("${openai.api.key}")
    private String openAIApiKey;
	 @Bean
	    public RequestInterceptor openAIRequestInterceptor() {
	        return requestTemplate -> {
	            requestTemplate.header("Authorization", "Bearer "+openAIApiKey);
	            requestTemplate.header("Content-Type", "application/json");
	        };
	    }
}
