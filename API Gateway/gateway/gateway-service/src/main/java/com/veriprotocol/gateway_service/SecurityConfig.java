package com.veriprotocol.gateway_service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {
	
	@Bean
	  SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
	    return http
	        .csrf(ServerHttpSecurity.CsrfSpec::disable)
	        .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable) // <-- disable Basic
	        .formLogin(ServerHttpSecurity.FormLoginSpec::disable) // <-- disable form login
	        .authorizeExchange(ex -> ex
	            .pathMatchers("/actuator/**").permitAll()
	            .pathMatchers("/api/**").authenticated()
	            .anyExchange().permitAll()
	        )
	        .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> {})) // <-- enable Bearer JWT
	        .build();
	  }

}
