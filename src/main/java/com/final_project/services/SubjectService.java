package com.final_project.services;

import java.util.Optional;

import com.final_project.dto.CreateSubjectDTO;
import com.final_project.dto.UpdateSubjectDTO;
import com.final_project.entities.SchoolClassSubjectEntity;
public interface SubjectService {
	
	
	
	public SchoolClassSubjectEntity CreateSubject(CreateSubjectDTO newSubject);
	public Iterable<SchoolClassSubjectEntity> GetAll();
	public Optional<SchoolClassSubjectEntity> GetById(int id);
	public SchoolClassSubjectEntity UpdateSubject(SchoolClassSubjectEntity currentSubject, UpdateSubjectDTO updatedSubject);
	public SchoolClassSubjectEntity DeleteSubject(SchoolClassSubjectEntity subject);
	

	
	
}
