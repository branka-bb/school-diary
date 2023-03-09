package com.final_project.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.dto.CreateTeacherDTO;
import com.final_project.dto.UpdateTeacherDTO;
import com.final_project.entities.Role;
import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.entities.TeacherEntity;
import com.final_project.repositories.TeacherRepository;

@Service
public class TeacherServiceImpl implements TeacherService {

	@Autowired
	public TeacherRepository teacherRepository;
	
	@Override
	public TeacherEntity CreateTeacher(CreateTeacherDTO newTeacher) {
		TeacherEntity teacher = new TeacherEntity();
		teacher.setPassword(newTeacher.getPassword());
		teacher.setFirstName(newTeacher.getFirstName());
		teacher.setLastName(newTeacher.getLastName());
		teacher.setUsername(newTeacher.getUsername());
		teacher.setRole(Role.ROLE_TEACHER);
		teacherRepository.save(teacher);
		
		return teacher;
	}
	
	
	@Override
	public Iterable<TeacherEntity> GetAll() {
		return teacherRepository.findAll();
	}
	
	
	@Override
	public Optional<TeacherEntity> GetById(int id) {
		return teacherRepository.findById(id);
	}
	
	
	@Override public TeacherEntity GetByUsername(String username) {
		return teacherRepository.findByUsername(username);
	}
	
	

	@Override
	public TeacherEntity UpdateTeacher(TeacherEntity currentTeacher, UpdateTeacherDTO updatedTeacher) {
		if (updatedTeacher.getFirstName() != null) {
			currentTeacher.setFirstName(updatedTeacher.getFirstName());
		}
		if (updatedTeacher.getLastName() != null) {
			currentTeacher.setLastName(updatedTeacher.getLastName());
		}
		if (updatedTeacher.getUsername() != null) {
			currentTeacher.setUsername(updatedTeacher.getUsername());
		}
		return teacherRepository.save(currentTeacher);
	}
	

	
	@Override
	public TeacherEntity DeleteTeacher(TeacherEntity admin) {
		teacherRepository.delete(admin);
		
		return admin;
	}


	@Override
	public TeacherEntity AddSubject(TeacherEntity teacher, SchoolClassSubjectEntity subject) {
		
		if (teacher.getTeacherSubjects() != null) {
			subject.setTeacher(teacher);
		}
		return teacherRepository.save(teacher);
	}
	
	
	
}
