package com.final_project.services;

import java.util.Optional;

import com.final_project.entities.MarkEntity;
import com.final_project.entities.MarkValue;
import com.final_project.entities.Semestar;

public interface MarkService {
	
	public MarkEntity RateStudent(MarkEntity mark);
	
	//public Iterable<MarkEntity> GetStudentMarks(Integer studentId);
	public Iterable<MarkEntity> GetAll();
	//public Iterable<MarkEntity> GetStudentsMarksForSemestar(Integer studentId, Semestar semestar);
	public Iterable<MarkEntity> GetStudentMarks(Integer studentId, Semestar semestar, String subjectName);
	public MarkEntity UpdateMarkValue(MarkEntity mark, MarkValue value);
	public Optional<MarkEntity> GetById(Integer id);
	
}
