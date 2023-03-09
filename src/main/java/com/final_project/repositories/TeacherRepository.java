package com.final_project.repositories;

import org.springframework.data.repository.CrudRepository;
import com.final_project.entities.TeacherEntity;

public interface TeacherRepository extends CrudRepository<TeacherEntity, Integer> {

	TeacherEntity findByUsername(String username);
	
}
