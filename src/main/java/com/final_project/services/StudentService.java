package com.final_project.services;


import java.util.Optional;

import com.final_project.dto.CreateStudentDTO;
import com.final_project.dto.UpdateStudentDTO;
import com.final_project.entities.ParentEntity;
import com.final_project.entities.StudentEntity;

public interface StudentService {

	public StudentEntity CreateStudent(CreateStudentDTO newStudent);
	public Iterable<StudentEntity> GetAll();
	public Optional<StudentEntity> GetById(int id);
	public StudentEntity GetByUsername(String username);
	public StudentEntity UpdateStudent(StudentEntity currentStudent, UpdateStudentDTO updatedStudent);
	public StudentEntity DeleteStudent(StudentEntity student);
	public StudentEntity SetParentForStudent(StudentEntity student, ParentEntity parent);


	
	
	
}
