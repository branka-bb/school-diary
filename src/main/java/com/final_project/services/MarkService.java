package com.final_project.services;

import java.util.Optional;

import com.final_project.entities.MarkEntity;
import com.final_project.entities.MarkValue;
import com.final_project.entities.Semestar;

public interface MarkService {
	
	public MarkEntity rateStudent(MarkEntity mark);
	public Iterable<MarkEntity> getAll();
	public Iterable<MarkEntity> getStudentMarks(Integer studentId, Semestar semestar, String subjectName);
	public MarkEntity updateMarkValue(MarkEntity mark, MarkValue value);
	public Optional<MarkEntity> getById(Integer id);
	
}
