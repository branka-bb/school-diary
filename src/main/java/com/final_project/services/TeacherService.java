package com.final_project.services;


import java.util.Optional;

import com.final_project.dto.CreateTeacherDTO;
import com.final_project.dto.UpdateTeacherDTO;
import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.entities.TeacherEntity;

public interface TeacherService {

	public TeacherEntity CreateTeacher(CreateTeacherDTO newTeacher);
	public Iterable<TeacherEntity> GetAll();
	public Optional<TeacherEntity> GetById(int id);
	public TeacherEntity GetByUsername(String username);
	public TeacherEntity UpdateTeacher(TeacherEntity currentTeacher, UpdateTeacherDTO updatedTeacher);
	public TeacherEntity DeleteTeacher(TeacherEntity teacher);
	public TeacherEntity AddSubject(TeacherEntity teacher, SchoolClassSubjectEntity subject);
	
	
}
