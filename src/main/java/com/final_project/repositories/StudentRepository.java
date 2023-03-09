package com.final_project.repositories;

import org.springframework.data.repository.CrudRepository;

import com.final_project.entities.StudentEntity;

public interface StudentRepository extends CrudRepository<StudentEntity, Integer> {

	StudentEntity findByUsername(String username);
	
}
