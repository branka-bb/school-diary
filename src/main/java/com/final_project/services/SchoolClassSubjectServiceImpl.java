package com.final_project.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.dto.CreateSchoolClassSubjectDTO;
import com.final_project.dto.UpdateSchoolClassSubjectDTO;
import com.final_project.entities.SchoolClassEntity;
import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.entities.SubjectEntity;
import com.final_project.entities.TeacherEntity;
import com.final_project.repositories.SchoolClassSubjectRepository;

@Service
public class SchoolClassSubjectServiceImpl implements SchoolClassSubjectService {

	@Autowired
	public SchoolClassSubjectRepository schoolClassSubjectRepository;

	@Autowired
	public TeacherService teacherService;

	@Override
	public SchoolClassSubjectEntity createSubject(CreateSchoolClassSubjectDTO newSubject, SubjectEntity subject, SchoolClassEntity schoolClass) {
		SchoolClassSubjectEntity schoolClassSubject = new SchoolClassSubjectEntity();
		
		if (newSubject.getTeacherId() != null) {
			Optional<TeacherEntity> optTeacher = teacherService.getById(newSubject.getTeacherId());
			schoolClassSubject.setTeacher(optTeacher.isEmpty() ? null : optTeacher.get());
		}
		
		schoolClassSubject.setSubject(subject);
		schoolClassSubject.setSchoolClass(schoolClass);
		schoolClassSubject.setWeeklyHours(newSubject.getWeeklyHours());
		
		schoolClassSubject = schoolClassSubjectRepository.save(schoolClassSubject);

		return schoolClassSubject;
	}

	@Override
	public Iterable<SchoolClassSubjectEntity> getAll() {
		return schoolClassSubjectRepository.findAll();
	}
	
	@Override
	public Optional<SchoolClassSubjectEntity> getById(int id) {
		return schoolClassSubjectRepository.findById(id);
	}
	
	@Override
	public Optional<SchoolClassSubjectEntity> getBySchoolClassIdAndSubjectId(Integer schoolClassId, Integer subjectId) {
		return schoolClassSubjectRepository.findBySchoolClassIdAndSubjectId(schoolClassId, subjectId);
	}


	@Override
	public SchoolClassSubjectEntity updateSubject(SchoolClassSubjectEntity currentSubject,
			UpdateSchoolClassSubjectDTO updatedSubject) {
		
		currentSubject.setWeeklyHours(updatedSubject.getWeeklyHours());
		
		return schoolClassSubjectRepository.save(currentSubject);
	}

	@Override
	public SchoolClassSubjectEntity deleteSubject(SchoolClassSubjectEntity subject) {
		schoolClassSubjectRepository.delete(subject);
		return subject;
	}
	
	@Override
	public SchoolClassSubjectEntity setTeacher(SchoolClassSubjectEntity schoolClassSubject, TeacherEntity teacher) {
		schoolClassSubject.setTeacher(teacher);
		
		return schoolClassSubjectRepository.save(schoolClassSubject);
	}
}
