package com.vivekSpringBootRest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vivekSpringBootRest.model.Employee;
import com.vivekSpringBootRest.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeRestController {

	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/saveEmp")
	public ResponseEntity<Object> insertEmployeeDetails(@RequestBody Employee employee) {
		
		Employee savedEmp = employeeService.saveEmployeeData(employee);
		
		return new ResponseEntity<>(savedEmp, HttpStatus.CREATED);
		
	}
	
}
