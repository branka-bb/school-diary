package com.final_project.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@JsonIgnoreProperties({ "handler", "hibernateLazyInitializer" })
public class TeacherEntity extends UserEntity {


	@JsonIgnore
	@OneToMany(mappedBy = "teacher", fetch = FetchType.LAZY, cascade = {CascadeType.REFRESH })
	private List<SchoolClassSubjectEntity> teacherSubjects = new ArrayList<>();

	/**
	 * 
	 */
	public TeacherEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param password
	 * @param firstName
	 * @param lastName
	 * @param username
	 */
	public TeacherEntity(Integer id, String password, String firstName, String lastName, String username) {
		super(id, password, firstName, lastName, username);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param teacherSubjects
	 */
	public TeacherEntity(List<SchoolClassSubjectEntity> teacherSubjects) {
		super();
		this.teacherSubjects = teacherSubjects;
	}

	public List<SchoolClassSubjectEntity> getTeacherSubjects() {
		return teacherSubjects;
	}

	public void setTeacherSubjects(List<SchoolClassSubjectEntity> teacherSubjects) {
		this.teacherSubjects = teacherSubjects;
	}


	
}
