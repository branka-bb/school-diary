package com.final_project.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@Table(name = "class")
@JsonIgnoreProperties({ "handler", "hibernateLazyInitializer" })
public class SchoolClassEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "class_id")
	private Integer id;
	@Column(name = "grade")
	private Grade grade;
	@Column(name = "name")
	private String name;
	
	@JsonIgnore
	@OneToMany(mappedBy = "schoolClass", fetch = FetchType.LAZY, cascade = {CascadeType.REFRESH })
	private List<StudentEntity> students = new ArrayList<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "schoolClass", fetch = FetchType.LAZY, cascade = {CascadeType.REFRESH })
	private List<SchoolClassSubjectEntity> classSubjects = new ArrayList<>();
	
	
	public SchoolClassEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	/**
	 * @param id
	 * @param grade
	 * @param name
	 * @param students
	 * @param classSubjects
	 */
	public SchoolClassEntity(Integer id, Grade grade, String name, List<StudentEntity> students,
			List<SchoolClassSubjectEntity> classSubjects) {
		super();
		this.id = id;
		this.grade = grade;
		this.name = name;
		this.students = students;
		this.classSubjects = classSubjects;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Grade getGrade() {
		return grade;
	}
	public void setGrade(Grade grade) {
		this.grade = grade;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<StudentEntity> getStudents() {
		return students;
	}
	public void setStudents(List<StudentEntity> students) {
		this.students = students;
	}
	public List<SchoolClassSubjectEntity> getClassSubjects() {
		return classSubjects;
	}
	public void setClassSubjects(List<SchoolClassSubjectEntity> classSubjects) {
		this.classSubjects = classSubjects;
	};
	
	
	
	
}
