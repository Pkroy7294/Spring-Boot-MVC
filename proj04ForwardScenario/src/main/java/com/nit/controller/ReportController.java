package com.nit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {
	
	@GetMapping("/generateReport")
	public String process() {
		return "forward:showReport";
	}
	
	@GetMapping("/showReport")
	public String showReport() {
		return "show_data";
	}

}
