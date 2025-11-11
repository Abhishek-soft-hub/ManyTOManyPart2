package com.example.RelationalMapping.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RelationalMapping.Repository.EmployeesRepository;
import com.example.RelationalMapping.entity.Employees;
@Service
public class EmployeeServiceImpl implements EmployeeService{
	@Autowired
	EmployeesRepository EmpRepo;

	@Override
	public void saveEmployee(Employees emp) {
		EmpRepo.save(emp);
		
	}

	@Override
	public List<Employees> getAllEmployee() {
		// TODO Auto-generated method stub
		return EmpRepo.findAll();
	}
	
	
	
	
	
	
	

}
