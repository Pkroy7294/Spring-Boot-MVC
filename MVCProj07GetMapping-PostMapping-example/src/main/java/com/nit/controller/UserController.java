package com.nit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.view.User;

@Controller
public class UserController {
	@GetMapping("/")
	public String userForm() {
		return "index";
	}
	
	@PostMapping("/user")
	public String saveUser(User user, Model model) {
		System.out.println(user);
		model.addAttribute("msg", "data save");
		return "index";
		
	}

}
