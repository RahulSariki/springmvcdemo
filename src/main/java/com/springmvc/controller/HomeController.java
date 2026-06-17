package com.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String home(ModelMap map) {
		map.addAttribute("msg","Welcome to SpringMVC ......");
		return "home";
	}
}
