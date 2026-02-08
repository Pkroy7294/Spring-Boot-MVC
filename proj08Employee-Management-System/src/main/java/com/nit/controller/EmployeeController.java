package com.nit.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nit.entity.Employee;
import com.nit.service.EmployeeService;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	
	@GetMapping("/list")
	public String listEmployee(Model model) {
		model.addAttribute("employees", service.getAllEmployees());
		return "list_employees";
	}
	
	@GetMapping("/add")
	public String addEmployee(Model model) {
		model.addAttribute("employee", new Employee());
		return "add-employee";
	}
	
	@PostMapping("/save")
	public String saveEmployee(@ModelAttribute("employee") Employee employee) {
		service.addEmployee(employee);
		return "redirect:/employee/list";
	}
	
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable("id") long id, Model model) {
		Optional<Employee> e = service.getEmployeeById(id);
		model.addAttribute("employee", e);
		return "edit-employee";
	}
	
	@PostMapping("/update")
	public String updateEmployee(@ModelAttribute("employee") Employee employee) {
		service.updateEmployee(employee);
		return "redirect:/employee/list";
	}

	@GetMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable("id") long id) {
		service.deleteEmployee(id);
		return "redirect:/employee/list";
	}

}
