package com.microservice1_1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeControllerApi {

	@GetMapping("/message") // this url is secured we can't access directly
	public String getMessage() {
		return "welcome";
	}
}

 