package com.nit.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nit.entity.Employee;
import com.nit.service.EmpService;

@Controller
@RequestMapping("/MVCProj06EmployeeTable")
public class EmployeeController {

    @Autowired
    private EmpService service;


    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("employees", service.getAllEmployees());
        return "employee_list";
    }


    @GetMapping("/add")
    public String addEmployeeForm() {
        return "add_employee";
    }

 
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        service.saveEmployee(employee);
        return "redirect:/";
    }


    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("emp", service.getEmployeeById(id));
        return "edit_employee";
    }


    @PostMapping("/update")
    public String updateEmployee(@PathVariable long id, @ModelAttribute Employee employee) {
        service.updateEmployee(id, employee);
        return "redirect:/";
    }


    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "redirect:/";
    }
}
