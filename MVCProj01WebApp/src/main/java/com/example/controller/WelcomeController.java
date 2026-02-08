package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/admin")
public class WelcomeController {
	@GetMapping("/welcome")
	public ModelAndView displayWelcomeMsg() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", "Welcome to spring web MVC......!!");
		mav.setViewName("index");
		return mav;
	}
	
	@RequestMapping(value = "/greet", method = RequestMethod.GET)
	public ModelAndView displayGoodMorning() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", "goodMorning for everyOne");
		mav.setViewName("index");
		return mav;
	}

}
