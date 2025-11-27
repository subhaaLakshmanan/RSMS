package com.ridsys.rsms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SwaggerController {
	
	@GetMapping("/api/test")
	    public String hello() {
	        return "Hello";
	    }
}
