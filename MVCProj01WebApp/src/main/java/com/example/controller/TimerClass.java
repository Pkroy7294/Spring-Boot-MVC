package com.example.controller;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/user")
public class TimerClass {
	@GetMapping("/personal")
	public ModelAndView showMessage() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", "hy name is pravin kumar");
		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/time")
	public ModelAndView showTime() {
		ModelAndView mav = new ModelAndView();
		Date d = new Date();
		
		LocalDate ld = LocalDate.of(2025, 10, 30);

		mav.addObject("msg", "now time is "+d);
		mav.setViewName("index");
		return mav;
	}

}
