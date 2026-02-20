package com.ridsys.rsms.security;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.client.RestTemplate;

import com.ridsys.rsms.security.jwt.AuthEntryPointJwt;
import com.ridsys.rsms.security.jwt.AuthTokenFilter;
import com.ridsys.rsms.service.Impl.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig {
	
	private static final String[] WHITE_LIST_URL = { "/api/v1/auth/**", "/v2/api-docs", "/v3/api-docs",
			"/v3/api-docs/**", "/swagger-resources", "/swagger-resources/**", "/configuration/ui",
			"/configuration/security", "/swagger-ui/**", "/webjars/**", "/api/auth/**","/swagger-ui.html",     
			"/api/test/**", "/api/file/**","/api/auth/","/api/node/**","/api/report/**","/authenticate" };
	
	@Autowired
	UserDetailsServiceImpl userDetailsService;
	
	@Autowired
	AuthEntryPointJwt unauthorizedHandler;
	
	@Bean
	public AuthTokenFilter authenticationJwtTokenFilter() {
		return new AuthTokenFilter();
}
	
	@Bean
	public RestTemplate restTemplate(RestTemplateBuilder builder) {
	    return builder
	            .setConnectTimeout(Duration.ofSeconds(10))
	            .setReadTimeout(Duration.ofSeconds(10))
	            .build();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
}

	@Bean
	public PasswordEncoder passwordEncoder() {
				return new BCryptPasswordEncoder();
	}
	
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//		System.out.println("invoking");
		http.cors().and().csrf().disable().exceptionHandling().authenticationEntryPoint(unauthorizedHandler).and()
		.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and().authorizeRequests()
		.antMatchers("/api/auth/**").permitAll()
		.antMatchers(WHITE_LIST_URL).permitAll()
//		.antMatchers("/api/area/**").permitAll()
//		.antMatchers("/api/bulk/**").permitAll()
//		.antMatchers("/api/cas/**").permitAll()
//		.antMatchers("/api/fingerprint/**").permitAll()
//		.antMatchers("/api/force/**").permitAll()
//		.antMatchers("/api/lcocommission/**").permitAll()
//		.antMatchers("/api/localchannel/**").permitAll()
//		.antMatchers("/api/log/**").permitAll()
//		.antMatchers("/api/mail/**").permitAll()
//		.antMatchers("/api/master/**").permitAll()
//		.antMatchers("/api/message/**").permitAll()
//		.antMatchers("/api/operator/**").permitAll()
//		.antMatchers("/api/package/**").permitAll()
//		.antMatchers("/api/scroll/**").permitAll()
//		.antMatchers("/api/allocation/**").permitAll()
//		.antMatchers("/api/subscriber/**").permitAll()
//		.antMatchers("/api/mso/**").permitAll()
//		.antMatchers("/api/sublco/**").permitAll()
		.anyRequest()
		.authenticated();
		http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);
        return http.build();
	}
}
