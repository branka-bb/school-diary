package com.final_project.repositories;

import org.springframework.data.repository.CrudRepository;

import com.final_project.entities.SchoolClassSubjectEntity;

public interface SubjectRepository extends CrudRepository<SchoolClassSubjectEntity, Integer> {
	
}