package com.final_project.repositories;

import org.springframework.data.repository.CrudRepository;

import com.final_project.entities.MarkEntity;
import com.final_project.entities.Semestar;

public interface MarkRepository extends CrudRepository<MarkEntity, Integer> {
	
	Iterable<MarkEntity> findAllByStudentId(Integer studentId);
	
	Iterable<MarkEntity> findAllByStudentIdAndSemestar(Integer studentId, Semestar semester);
	
	Iterable<MarkEntity> findAllByStudentIdAndSemestarAndClassSubjectSubjectNameStartsWithIgnoreCase(Integer studentId, Semestar semester, String name);
	
	Iterable<MarkEntity> findAllByStudentIdAndClassSubjectSubjectNameStartsWithIgnoreCase(Integer studentId, String name);
}
