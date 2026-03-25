package com.omwwmo.catndog.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
	@GetMapping("/select")
	public String upload() throws Exception {
		return "classifier";
	}
}
