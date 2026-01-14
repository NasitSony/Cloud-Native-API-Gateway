package com.veriprotocol.user_service.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

@RestController
//@RequestMapping("/api")
public class UserController {

	@GetMapping("/users/health")
	  public Map<String, Object> health() {
	    return Map.of("status", "ok", "service", "user-service");
	  }

	  @GetMapping("/users/me")
	  public Map<String, Object> me(@AuthenticationPrincipal Jwt jwt) {
	    return Map.of(
	    		"sub", jwt.getSubject(),
                "preferred_username", jwt.getClaimAsString("preferred_username"),
                "email", jwt.getClaimAsString("email"),
                "issuer", jwt.getIssuer().toString()
	    );
	  }
	  
	  
}
