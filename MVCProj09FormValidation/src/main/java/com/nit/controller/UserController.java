package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.entity.User;
import com.nit.repository.UserRepository;

@Controller
public class UserController {

    @Autowired
    private UserRepository repo;
    

    @GetMapping("/form")
    public String loadForm(Model model) {
        model.addAttribute("userForm", new User());
        return "index"; 
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute("userForm") User user, Model model) {

        repo.save(user);  

        model.addAttribute("msg", "User Registered Successfully!");


        model.addAttribute("userForm", new User());

        return "index"; 
    }
}
