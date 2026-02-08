package com.nit.service;

import java.util.List;

import com.nit.entity.Employee;

public interface EmpService {
    Employee saveEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employee);

    String deleteEmployee(Long id);
}
