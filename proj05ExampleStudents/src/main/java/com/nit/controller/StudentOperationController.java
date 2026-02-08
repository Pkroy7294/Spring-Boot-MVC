package com.nit.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.entity.Student;

@Controller
public class StudentOperationController {
	@GetMapping("/")
	public String showHomePage() {
		return "welcome";
	}

	@GetMapping("/register")
	public String showStudentFormPage() {
		return "registorStudent";
	}

	@PostMapping("/register")
	public String registorStudent(Map<String, Object> map, @ModelAttribute("stud") Student st) {
		System.out.println(st);
		return "show_result";
	}

}
