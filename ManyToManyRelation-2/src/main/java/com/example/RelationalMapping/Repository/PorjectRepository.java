package com.example.RelationalMapping.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.RelationalMapping.entity.Project;
@Repository
public interface PorjectRepository extends JpaRepository<Project, Integer>{

}
