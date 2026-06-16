package com.itccloud.mwccdc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	//Processing request http://localhost:8080/
	@GetMapping("/")
	public String index() {
		return "index-form";
		
	}
}
