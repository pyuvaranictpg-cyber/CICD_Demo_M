package com.wipro.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/docker")
@RestController
public class WelcomeController {
	@GetMapping
	public String welcome() {
		return "Welcome to CICD Pipeline";
	}

}

