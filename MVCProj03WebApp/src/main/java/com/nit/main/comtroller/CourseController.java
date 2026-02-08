package com.nit.main.comtroller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/course")
public class CourseController {
	
	@GetMapping("/details")
	@ResponseBody
	public String getCoursePrice(String name, String trainer) {
		
		if(name.equals("java")) {
			String msg = name +" By "+ trainer +" Starting from 1 Noumber";
			return msg;
		}
		else if(name.equalsIgnoreCase("SpringBoot")) {
			String msg = name+" By "+ trainer + " Starting form 5 Noumber";
			return msg;
		}
		
		return "Contect admin : 7294020756";
	}
}
