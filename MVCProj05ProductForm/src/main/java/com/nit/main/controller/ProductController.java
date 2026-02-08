package com.nit.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    @GetMapping(value = {"/", "/loadForm"})
    public String loadForm() {
        return "index";
    }

    @PostMapping("/saveProduct")
    public String handleSubmitBtn(
            @RequestParam("pid") String pid,
            @RequestParam("pName") String pName,
            @RequestParam("price") String price,
            Model model) {

        System.out.println("Product ID: " + pid + ", Product Name: " + pName + ", Product Price: " + price);

        model.addAttribute("msg", "Product saved to catalog successfully!");

        return "Success";
    }
}
