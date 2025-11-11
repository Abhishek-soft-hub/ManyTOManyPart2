package com.example.RelationalMapping.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.RelationalMapping.entity.Employees;
@Repository
public interface EmployeesRepository extends JpaRepository<Employees, Integer> {

}
