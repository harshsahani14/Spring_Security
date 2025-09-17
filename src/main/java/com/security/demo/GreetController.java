package com.security.demo;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class GreetController {
	
	@GetMapping("/")
	public String greet( HttpServletRequest request ) {
		
		return "Greetings " + request.getSession().getId();
	}
	
	@PostMapping("/post")
	public String postRequest() {
		return "Post Request";
	}
	
	@GetMapping("/csrf")
	public CsrfToken getCsrfToken( HttpServletRequest request ) {
		return (CsrfToken) request.getAttribute("_csrf");
	}
}
