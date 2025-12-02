package com.tech.employee_management.service;


import com.tech.employee_management.dto.EmployeeRequest;
import com.tech.employee_management.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(EmployeeRequest request);

    Employee getEmployeeById(Long id);

    List<Employee> getAllEmployees();

    Employee updateEmployee(Long id, EmployeeRequest request);

    void deleteEmployee(Long id);
}
