package com.example.RelationalMapping.Service;

import java.util.List;

import com.example.RelationalMapping.entity.Project;

public interface ProjectService {
	
	public void saveProject(Project p);
	public List<Project> getAllProject();
	public void assignProject(int pId , int eId);
	
	

}
