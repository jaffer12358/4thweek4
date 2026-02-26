package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.modelorentity.Employee;
import com.example.demo.services.MyServices;

@RestController
@RequestMapping("/employee")
public class MyController {

	@Autowired
	private MyServices service;

	@GetMapping
	public List<Employee> getAllEmployee() {
		return service.getAllEmployee();
	}

	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable int id) {
		return service.getEmployeeById(id);
	}

	@PostMapping
	public String addEmployee(@RequestBody Employee employee) {
		return service.addEmployee(employee);
	}

	@PutMapping("/{id}")
	public String updateEmployee(@PathVariable int id, @RequestBody Employee employee) {
		return service.updateEmployee(id, employee);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable int id) {
		return service.deleteEmployee(id);
	}
}