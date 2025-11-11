package com.example.RelationalMapping.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.RelationalMapping.Service.EmployeeService;
import com.example.RelationalMapping.entity.Employees;

@RestController
public class EmployeeController {

	@Autowired
	EmployeeService service;

	@PostMapping("employee")
	public ResponseEntity createEmployee(@RequestBody Employees employee) {
		service.saveEmployee(employee);
		return new ResponseEntity("employee are save", HttpStatus.CREATED);
	}

}
