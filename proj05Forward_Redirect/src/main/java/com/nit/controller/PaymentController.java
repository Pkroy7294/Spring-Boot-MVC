package com.nit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaymentController {

	@GetMapping("/checkout")
	public String process() {
		return "forward:verifyCart";
	}

	@GetMapping("/verifyCart")
	public String displayMessage() {
		return "redirect:/paymentSucess";
	}

	@GetMapping("/paymentSucess")
	public String display() {
		return "success";
	}
}
