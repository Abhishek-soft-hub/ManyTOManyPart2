package com.example.RelationalMapping.Service;

import java.util.List;

import com.example.RelationalMapping.entity.Employees;

public interface EmployeeService {
	
	public void saveEmployee(Employees emp);
	public List<Employees> getAllEmployee();

}
