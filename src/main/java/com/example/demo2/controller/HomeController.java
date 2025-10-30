package com.example.demo2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String indexGet(Model model) {
		model.addAttribute("msg", "(접속자 : admin)");
		
		return "index";
	}
}
