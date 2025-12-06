package com.spring.service.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {
	
	@GetMapping("/welcome")
	public String welcomeWorld() {
		return "Welcome to demo application";
	}
	

	@GetMapping("/hello")
	public String helloWorld() {
		return "Hello to demo application";
	}
	

}
