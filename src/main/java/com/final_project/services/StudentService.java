package com.final_project.services;


import java.util.Optional;

import com.final_project.dto.CreateStudentDTO;
import com.final_project.dto.UpdateStudentDTO;
import com.final_project.entities.ParentEntity;
import com.final_project.entities.StudentEntity;

public interface StudentService {

	public StudentEntity createStudent(CreateStudentDTO newStudent);
	public Iterable<StudentEntity> getAll();
	public Optional<StudentEntity> getById(int id);
	public StudentEntity getByUsername(String username);
	public StudentEntity updateStudent(StudentEntity currentStudent, UpdateStudentDTO updatedStudent);
	public StudentEntity deleteStudent(StudentEntity student);
	public StudentEntity setParentForStudent(StudentEntity student, ParentEntity parent);


	
	
	
}
