package com.nit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.model.LeaveApplication;

@Controller

public class LeaveController {
	
	@GetMapping("/")
	public String showLeaveForm(Model model) {
		model.addAttribute("leave", new LeaveApplication());
		return "apply-leave";
	}

	@PostMapping("/submitLeave")
	public String submitLeave(@ModelAttribute("leave") LeaveApplication leaveApp, Model model){
		model.addAttribute("leave", leaveApp);
		return "leave-success";
	}
}
