package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repos.MyRepo;
import com.example.demo.exception.EmployeeNotFoundException;
import com.example.demo.modelorentity.Employee;

@Service
public class MyServices {

	@Autowired
	private MyRepo repo;

	// GET ALL
	public List<Employee> getAllEmployee() {
		return repo.findAll();
	}

	// GET BY ID
	public Employee getEmployeeById(int id) {
		return repo.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));
	}

	// ADD
	public String addEmployee(Employee employee) {
		repo.save(employee);
		return "Employee Added Successfully";
	}

	// UPDATE
	public String updateEmployee(int id, Employee updateEmployee) {
		Employee emp = repo.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));

		emp.setName(updateEmployee.getName());
		emp.setAge(updateEmployee.getAge());
		emp.setSalary(updateEmployee.getSalary());
		emp.setDesig(updateEmployee.getDesig());

		repo.save(emp);
		return "Employee Updated Successfully";
	}

	// DELETE
	public String deleteEmployee(int id) {
		if (!repo.existsById(id)) {
			throw new EmployeeNotFoundException("Employee not found with ID: " + id);
		}
		repo.deleteById(id);
		return "Employee Deleted Successfully";
	}
}