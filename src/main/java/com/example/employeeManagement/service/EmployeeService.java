package com.example.employeeManagement.service;

import java.util.List;
import java.util.Optional;

import com.example.employeeManagement.model.Employee;

public interface EmployeeService {
	List<Employee> getAllEmployees();
	Employee createEmployee(Employee employee);
	Optional<Employee> getEmployeeById(Long id);
	Employee updateEmployee(Long id, Employee updatedEmployee);
	void deleteEmployee(Long id);
	

}
