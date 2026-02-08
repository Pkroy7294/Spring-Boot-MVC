package com.nit.main.comtroller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/book")
public class BookController {
	
	@GetMapping("/price")
	@ResponseBody
	public String getBookPrice(String str) {
		String msg = "The Book price of "+ str +" is  : 450.00 INR";
		return msg;
	}

}
