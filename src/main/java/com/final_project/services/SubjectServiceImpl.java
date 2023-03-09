package com.final_project.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.dto.CreateSubjectDTO;
import com.final_project.dto.UpdateSubjectDTO;
import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.entities.SubjectEntity;
import com.final_project.entities.TeacherEntity;
import com.final_project.repositories.SubjectRepository;

@Service
public class SubjectServiceImpl implements SubjectService {

	@Autowired
	public SubjectRepository subjectRepository;

	@Autowired
	public TeacherService teacherService;
	
//	@Autowired
//	public SchoolClassService schoolClassService;
//	
//	@Autowired
//	public SubjectService subjectService;
	

	@Override
	public SchoolClassSubjectEntity CreateSubject(CreateSubjectDTO newSubject) {
		SchoolClassSubjectEntity subject = new SchoolClassSubjectEntity();
		
//		if (newSubject.getTeacherId() != null) {
//			Optional<TeacherEntity> optTeacher = teacherService.GetById(newSubject.getTeacherId());
//			subject.setTeacher(optTeacher.isEmpty() ? null : optTeacher.get());
//		}
//		
//		if (newSubject.getSubjectId() != null) {
//			Optional<SubjectEntity> optTeacher = subjectService.GetById(newSubject.getSubjectId());
//			subject.setTeacher(optTeacher.isEmpty() ? null : optTeacher.get());
//		}
//		
//		subject.setWeeklyHours(newSubject.getWeeklyHours());
//		subject.setSchoolClass(newSubject.getSchoolClass());
//		subject.setSubject(newSubject.getSubject());
//		subject.setTeacher(newSubject.getTeacher());
//		
		return subject;
	}

	@Override
	public Iterable<SchoolClassSubjectEntity> GetAll() {
		return subjectRepository.findAll();
	}
	
	@Override
	public Optional<SchoolClassSubjectEntity> GetById(int id) {
		return subjectRepository.findById(id);
	}


	@Override
	public SchoolClassSubjectEntity UpdateSubject(SchoolClassSubjectEntity currentSubject,
			UpdateSubjectDTO updatedSubject) {
		if (updatedSubject.getWeeklyHours() != null) {
			currentSubject.setWeeklyHours(updatedSubject.getWeeklyHours());
		}
		if (updatedSubject.getSchoolClass() != null) {
			currentSubject.setSchoolClass(updatedSubject.getSchoolClass());
		}
		if (updatedSubject.getSubject() != null) {
			currentSubject.setSubject(updatedSubject.getSubject());
		}
		if (updatedSubject.getTeacher() != null) {
			currentSubject.setTeacher(updatedSubject.getTeacher());
		}
		return subjectRepository.save(currentSubject);
	}

	@Override
	public SchoolClassSubjectEntity DeleteSubject(SchoolClassSubjectEntity subject) {
		subjectRepository.delete(subject);
		return subject;
	}
}
