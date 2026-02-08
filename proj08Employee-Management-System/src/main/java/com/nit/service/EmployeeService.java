package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nit.entity.Employee;
import com.nit.repository.EmployeeRepository;

@Service
public class EmployeeService implements IEmployeeService {
	private final EmployeeRepository repo;

	public EmployeeService(EmployeeRepository repo) {
		this.repo = repo;
	}

	@Override
	public Employee addEmployee(Employee e) {

		return repo.save(e);
	}

	@Override
	public List<Employee> getAllEmployees() {

		return repo.findAll();
	}

	@Override
	public Optional<Employee> getEmployeeById(Long id) {

		return repo.findById(id);
	}

	@Override
	public Employee updateEmployee(Employee e) {

		return repo.save(e);
	}

	@Override
	public void deleteEmployee(Long id) {
		repo.deleteById(id);

	}

	@Override
	public List<Employee> searchByName(String name) {
		return repo.findByNameContainingIgnoreCase(name);
	}

}
