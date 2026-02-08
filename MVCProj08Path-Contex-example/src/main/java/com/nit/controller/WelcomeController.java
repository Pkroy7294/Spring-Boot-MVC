package com.nit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class WelcomeController {

    @GetMapping("/welcome")          //http://localhost:8080/welcome?name=Pravin

    public ModelAndView message(@RequestParam(required = true) String name) {
        String msgText = name + " Welcome to RP Company";
        ModelAndView mav = new ModelAndView("index");
        mav.addObject("msg", msgText);
        return mav;
    }

    @GetMapping("/greet")      //http://localhost:8080/greet?name=Pravin

    public String getGreetMsg(@RequestParam(required = true) String name, Model model) {
        String message = name + " Good Evening....!";
        model.addAttribute("msg", message);
        return "index";
    }
}
