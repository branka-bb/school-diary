package com.final_project.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.final_project.entities.SchoolClassSubjectEntity;

public interface SchoolClassSubjectRepository extends CrudRepository<SchoolClassSubjectEntity, Integer> {
	
	Optional<SchoolClassSubjectEntity> findBySchoolClassIdAndSubjectId(Integer schoolClassId, Integer subjectId);
}