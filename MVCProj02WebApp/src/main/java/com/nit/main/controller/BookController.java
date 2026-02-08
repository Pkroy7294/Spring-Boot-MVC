package com.nit.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BookController {
	 @GetMapping("/bookdata")
	public String getBookData(Model model) {
		model.addAttribute("name", "spring Boot");
		model.addAttribute("author", "ajit");
		model.addAttribute("price", 5000.00);
		
		return "Book-data";
		
	}

}
