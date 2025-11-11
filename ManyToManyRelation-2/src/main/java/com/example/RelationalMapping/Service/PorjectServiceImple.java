package com.example.RelationalMapping.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RelationalMapping.Repository.EmployeesRepository;
import com.example.RelationalMapping.Repository.PorjectRepository;
import com.example.RelationalMapping.entity.Employees;
import com.example.RelationalMapping.entity.Project;

@Service
public class PorjectServiceImple implements ProjectService {
	@Autowired
	PorjectRepository projectRepo;
	@Autowired
	EmployeesRepository empRepo;

	@Override
	public void saveProject(Project p) {
		projectRepo.save(p);

	}

	@Override
	public List<Project> getAllProject() {

		return projectRepo.findAll();
	}

	@Override
	public void assignProject(int pId, int eId) {
		Employees emp = empRepo.findById(eId).get();

		Project project = projectRepo.findById(pId).get();

		project.getEmployees().add(emp);
		 projectRepo.save(project);
	}

}
