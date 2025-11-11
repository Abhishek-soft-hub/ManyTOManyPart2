package com.example.RelationalMapping.controller;

import java.net.ResponseCache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.RelationalMapping.Service.ProjectService;
import com.example.RelationalMapping.entity.Project;

@RestController
public class ProjectConrtoller {
	@Autowired
	ProjectService service;

	@PostMapping("project")
	public ResponseEntity saveProject(@RequestBody Project p) {
		service.saveProject(p);
		return new ResponseEntity("project are save", HttpStatus.CREATED);

	}

	@PostMapping("projects")
	public ResponseEntity getAllProject() {
		return new ResponseEntity(service.getAllProject(), HttpStatus.OK);
	}

	@GetMapping("assign/{pId}/{eId}")
	public ResponseEntity assignProject(@PathVariable int pId, @PathVariable int eId) {
		service.assignProject(pId, eId);
		return new ResponseEntity("assign employee to project sucessfull", HttpStatus.OK);

	}

}
