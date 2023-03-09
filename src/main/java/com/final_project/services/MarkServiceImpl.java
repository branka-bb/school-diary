package com.final_project.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.entities.MarkEntity;
import com.final_project.entities.MarkValue;
import com.final_project.entities.Semestar;
import com.final_project.repositories.MarkRepository;

@Service
public class MarkServiceImpl implements MarkService {

	@Autowired
	public MarkRepository markRepository;
	
	@Override
	public MarkEntity RateStudent(MarkEntity mark) {
		return markRepository.save(mark);
	}
	
	@Override
	public Iterable<MarkEntity> GetStudentMarks(Integer studentId, Semestar semestar, String subjectName) {
		if (semestar != null) {
			if (subjectName != null && ! subjectName.isEmpty()) {
				return	markRepository.findAllByStudentIdAndSemestarAndClassSubjectSubjectNameStartsWithIgnoreCase(studentId, semestar, subjectName);
			} 
			return markRepository.findAllByStudentIdAndSemestar(studentId, semestar);
			
		} else if (subjectName != null && ! subjectName.isEmpty()) {
			return markRepository.findAllByStudentIdAndClassSubjectSubjectNameStartsWithIgnoreCase(studentId, subjectName);
		} 
		
		return markRepository.findAllByStudentId(studentId);
	}

	@Override
	public Iterable<MarkEntity> GetAll() {
		return markRepository.findAll();
	}
	
	@Override
	public MarkEntity UpdateMarkValue(MarkEntity mark, MarkValue value) {
		mark.setMarkValue(value);
		
		mark = markRepository.save(mark);
		
		return mark;
	}
	
	@Override
	public Optional<MarkEntity> GetById(Integer id) {
		return markRepository.findById(id);
	}
	
//	@Override
//	public Iterable<MarkEntity> GetStudentsMarksForSemestar(Integer studentId, Semestar semestar) {
//		return markRepository.findAllByStudentIdAndSemestar(studentId, semestar);
//	}
}
