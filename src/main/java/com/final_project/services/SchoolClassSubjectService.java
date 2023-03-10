package com.final_project.services;

import java.util.Optional;

import com.final_project.dto.CreateSchoolClassSubjectDTO;
import com.final_project.dto.UpdateSchoolClassSubjectDTO;
import com.final_project.entities.SchoolClassEntity;
import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.entities.SubjectEntity;
import com.final_project.entities.TeacherEntity;
public interface SchoolClassSubjectService {
	
	
	
	public SchoolClassSubjectEntity createSubject(CreateSchoolClassSubjectDTO newSubject, SubjectEntity subject, SchoolClassEntity schoolClass);
	public Iterable<SchoolClassSubjectEntity> getAll();
	public Optional<SchoolClassSubjectEntity> getById(int id);
	public Optional<SchoolClassSubjectEntity> getBySchoolClassIdAndSubjectId(Integer schoolClassId, Integer subjectId);
	public SchoolClassSubjectEntity updateSubject(SchoolClassSubjectEntity currentSubject, UpdateSchoolClassSubjectDTO updatedSubject);
	public SchoolClassSubjectEntity deleteSubject(SchoolClassSubjectEntity subject);
	public SchoolClassSubjectEntity setTeacher(SchoolClassSubjectEntity schoolClassSubject, TeacherEntity teacher);
	

	
	
}
