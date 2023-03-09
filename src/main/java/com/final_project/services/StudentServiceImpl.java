package com.final_project.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.dto.CreateStudentDTO;
import com.final_project.dto.UpdateStudentDTO;
import com.final_project.entities.ParentEntity;
import com.final_project.entities.Role;
import com.final_project.entities.SchoolClassEntity;
import com.final_project.entities.StudentEntity;
import com.final_project.repositories.ParentRepository;
import com.final_project.repositories.SchoolClassRepository;
import com.final_project.repositories.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	public StudentRepository studentRepository;
	
	@Autowired
	public SchoolClassRepository schoClassRepository;
	
	@Autowired
	public ParentRepository parentRepository;
	
	@Override
	public StudentEntity CreateStudent(CreateStudentDTO newStudent) {
		StudentEntity student = new StudentEntity();
		student.setPassword(newStudent.getPassword());
		student.setFirstName(newStudent.getFirstName());
		student.setLastName(newStudent.getLastName());
		student.setUsername(newStudent.getUsername());
		student.setRole(Role.ROLE_STUDENT);
		student.setSchoolClass(schoClassRepository.findById(newStudent.getSchoolClassId()).get());

		if (newStudent.getParentId() != null) {
			Optional<ParentEntity> parent = parentRepository.findById(newStudent.getParentId());
			if (!parent.isEmpty()) {
				student.setParent(parent.get());
			}
		}

		studentRepository.save(student);
		
		return student;
	}

	@Override
	public Iterable<StudentEntity> GetAll() {
		return studentRepository.findAll();
	}

	@Override
	public Optional<StudentEntity> GetById(int id) {
		return studentRepository.findById(id);
	}

	@Override
	public StudentEntity GetByUsername(String username) {
		return studentRepository.findByUsername(username);
	}

	@Override
	public StudentEntity UpdateStudent(StudentEntity currentStudent, UpdateStudentDTO updatedStudent) {
		if (updatedStudent.getFirstName() != null) {
			currentStudent.setFirstName(updatedStudent.getFirstName());
		}
		if (updatedStudent.getLastName() != null) {
			currentStudent.setLastName(updatedStudent.getLastName());
		}
		if (updatedStudent.getUsername() != null) {
			currentStudent.setUsername(updatedStudent.getUsername());
		}
		return studentRepository.save(currentStudent);
	}

	@Override
	public StudentEntity DeleteStudent(StudentEntity student) {
		studentRepository.delete(student);

		return student;
	}

	@Override
	public StudentEntity SetParentForStudent(StudentEntity student, ParentEntity parent) {
		
		student.setParent(parent);
		studentRepository.save(student);

		return student;
	}
	
}
