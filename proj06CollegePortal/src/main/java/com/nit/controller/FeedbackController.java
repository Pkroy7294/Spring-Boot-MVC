package com.nit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.model.StudentFeedback;

@Controller
public class FeedbackController {
		
	@GetMapping("/feedBack")
	public String feedBack(Model model) {
		model.addAttribute("feedback", new StudentFeedback());
		return "feedBack";
	}
	
	 @PostMapping("/submitFeedback")
	    public String submitForm(@ModelAttribute("feedback") StudentFeedback feedback, Model model) {
	        model.addAttribute("feedback", feedback);
	        return "feedback-success";
	    }
	 
}
