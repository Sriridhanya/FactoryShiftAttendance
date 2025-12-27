package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Employee;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employee);

    List<Employee> getAllEmployees();
}
