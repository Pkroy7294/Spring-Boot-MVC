package com.nit.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CarController {
	@GetMapping("/price/{carName}")
	@ResponseBody
	public String getPriceCar(@PathVariable("carName") String carName) {
		String msg = carName + " is 7.50 Lakh";
		return msg;
	}
	
	@GetMapping("/details/{carName}/{location}/{branch}")
	@ResponseBody
	public String getCheckDetails(@PathVariable("carName") String carName, @PathVariable("location")String location, @PathVariable("branch") String branch) {
		String msg = "In" + " CarName: " + carName + " location: "+ location + "Branch: " + branch;
		return msg;
	}

}
