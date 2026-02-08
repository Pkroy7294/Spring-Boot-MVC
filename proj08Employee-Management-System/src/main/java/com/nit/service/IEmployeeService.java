package com.nit.service;

import java.util.List;
import java.util.Optional;

import com.nit.entity.Employee;

public interface IEmployeeService {
	Employee addEmployee(Employee e);

	List<Employee> getAllEmployees();
	
	Optional<Employee> getEmployeeById(Long id);

	Employee updateEmployee(Employee e);

	void deleteEmployee(Long id);

	List<Employee> searchByName(String name);
}
