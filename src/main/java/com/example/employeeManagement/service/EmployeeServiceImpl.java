package com.example.employeeManagement.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeeManagement.model.Employee;
import com.example.employeeManagement.repository.EmployeeRepository;


@Service
public class EmployeeServiceImpl implements EmployeeService{
	@Autowired
	private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

	@Override
	public List<Employee> getAllEmployees() {
		
		return employeeRepository.findAll();
	}

	@Override
	public Employee createEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public Employee updateEmployee(Long id, Employee updatedEmployee) {
	    Optional<Employee> optionalEmployee = employeeRepository.findById(id);
	    
	    if (optionalEmployee.isPresent()) {
	        Employee employee = optionalEmployee.get();
	        employee.setName(updatedEmployee.getName());
	        employee.setRole(updatedEmployee.getRole());
	        employee.setSalary(updatedEmployee.getSalary());
	        return employeeRepository.save(employee);
	    } else {
	        return null; // or throw an exception
	    }
	}

	@Override
	public Optional<Employee> getEmployeeById(Long id) {
		
		return employeeRepository.findById(id);
	}

	@Override
	public void deleteEmployee(Long id) {
		employeeRepository.deleteById(id);
		
	}

	

}
