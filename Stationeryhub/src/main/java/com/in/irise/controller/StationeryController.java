package com.in.irise.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class StationeryController {
	
	@GetMapping("/welcome")
	public String getMessage() {
		return "Welcome to Stationery Hub Application!";
	}

}
