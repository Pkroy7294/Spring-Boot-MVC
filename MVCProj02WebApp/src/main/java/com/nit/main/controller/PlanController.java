package com.nit.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.nit.main.pojo.Plan;

@Controller
public class PlanController {
	@GetMapping("/plandata")
	@ResponseBody
	public Plan getPlan() {
		ModelAndView mav = new ModelAndView();
		Plan p = new Plan();
		p.setId(10);
		p.setName("Rahul");
		p.setStatus("Approve");
//		
//		mav.addObject("Plan",p);
//		mav.setViewName("plan-data");
		return p;
	}

}
