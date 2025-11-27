package com.ridsys.rsms.security;

import java.util.Collections;

import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.cloud.openfeign.support.SpringEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.fasterxml.jackson.databind.ObjectMapper;

import feign.RequestInterceptor;
import feign.codec.Encoder;

@Configuration
public class HybridClientConfig {
	 private final ObjectMapper objectMapper;

	    public HybridClientConfig(ObjectMapper objectMapper) {
	        this.objectMapper = objectMapper;
	    }

	    @Bean
	    public Encoder feignEncoder() {
	    	  HttpMessageConverter<?> converter = new MappingJackson2HttpMessageConverter(objectMapper);
	          return new SpringEncoder(() -> new HttpMessageConverters(Collections.singletonList(converter)));
	    }
	    
	    @Bean
		public RequestInterceptor hybridrequestInterceptor() {
//		    return requestTemplate -> {
//		        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		        if (authentication != null && authentication.getCredentials() instanceof String) {
//		            String token = (String) authentication.getCredentials();
//		            System.out.println("Adding JWT to hybridFeign: Bearer " + token); // DEBUG
//		            requestTemplate.header("Authorization", "Bearer " + token);
//		        } else {
//		            System.out.println("WARNING: No authentication or token found in SecurityContext");
//		        }
////		    };
		    
	    	return requestTemplate -> {
	    		if (!requestTemplate.path().startsWith("/v1/chat")) {
	                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	                if (authentication != null && authentication.getCredentials() instanceof String) {
	                    String token = (String) authentication.getCredentials();
	                    System.out.println("Adding JWT to hybridFeign: Bearer " + token); // DEBUG
	                    requestTemplate.header("Authorization", "Bearer " + token);
	                }
	            }
	        };
		    
		}
}
