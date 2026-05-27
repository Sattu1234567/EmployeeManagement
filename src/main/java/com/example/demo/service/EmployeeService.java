package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;
	
	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}
	public List<Employee> getAllEmployee(){
		return repository.findAll();
	}
	public Employee getEmployeeById(Long id) {
		Optional<Employee> emp=repository.findById(id);
		return emp.orElse(null);
	}
	public String deleteEmployee(Long id) {
		repository.deleteById(id);
		return "Employee Deleted Successfully";
	}
	public Employee updateEmployee(Long id,Employee employee) {
		Employee existing=repository.findById(id).orElse(null);
		existing.setName(employee.getName());
		existing.setEmail(employee.getEmail());
		existing.setDepartment(employee.getDepartment());
		existing.setSalary(employee.getSalary());
		return repository.save(existing);
	}
}
