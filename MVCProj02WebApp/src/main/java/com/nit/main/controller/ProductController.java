package com.nit.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.nit.main.pojo.Product;

@Controller
public class ProductController {
	
	@GetMapping("/productdata")
	public ModelAndView getProductData() {
		
		ModelAndView mav = new ModelAndView();
		Product pobj = new Product();
		pobj.setId(101);
		pobj.setName("keybord");
		pobj.setPrice(1500d);
		
		mav.addObject("Product", pobj);
		mav.setViewName("product-data");
		
		return mav;
		
	}

}
