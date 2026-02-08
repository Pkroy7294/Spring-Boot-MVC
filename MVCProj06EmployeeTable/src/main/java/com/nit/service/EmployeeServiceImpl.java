package com.nit.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Employee;
import com.nit.repository.EmpRepo;

@Service
public class EmployeeServiceImpl implements EmpService {

    @Autowired
    private EmpRepo repo;

    @Override
    public Employee saveEmployee(Employee employee) {
        return repo.save(employee);
    }
 
    @Override
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Employee updateEmployee(Long id, Employee e) {
        Employee old = repo.findById(id).orElse(null);
        if (old != null) {
            old.setName(e.getName());
            old.setEmail(e.getEmail());
            old.setSalary(e.getSalary());
            return repo.save(old);
        }
        return null;
    }

    @Override
    public String deleteEmployee(Long id) {
        repo.deleteById(id);
        return "Employee Deleted Successfully!";
    }
}

