package com.final_project.entities;


import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@JsonIgnoreProperties({ "handler", "hibernateLazyInitializer" })
public class StudentEntity extends UserEntity {

	@ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.LAZY)
	@JoinColumn(name = "school_class")
	private SchoolClassEntity schoolClass;
	
	@ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.LAZY)
	@JoinColumn(name = "parent")
	private ParentEntity parent;
	
	@JsonIgnore
	@OneToMany(mappedBy = "student", fetch = FetchType.LAZY, cascade = {CascadeType.REFRESH })
	public List<MarkEntity> marks = new ArrayList<>();

	/**
	 * 
	 */
	public StudentEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param password
	 * @param firstName
	 * @param lastName
	 * @param username
	 * @param role
	 */
	public StudentEntity(Integer id, String password, String firstName, String lastName, String username) {
		super(id, password, firstName, lastName, username);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param schoolClass
	 * @param parent
	 * @param marks
	 */
	public StudentEntity(SchoolClassEntity schoolClass, ParentEntity parent, List<MarkEntity> marks) {
		super();
		this.schoolClass = schoolClass;
		this.parent = parent;
		this.marks = marks;
	}

	public SchoolClassEntity getSchoolClass() {
		return schoolClass;
	}

	public void setSchoolClass(SchoolClassEntity schoolClass) {
		this.schoolClass = schoolClass;
	}

	public ParentEntity getParent() {
		return parent;
	}

	public void setParent(ParentEntity parent) {
		this.parent = parent;
	}

	public List<MarkEntity> getMarks() {
		return marks;
	}

	public void setMarks(List<MarkEntity> marks) {
		this.marks = marks;
	}
	
	
	
	
}
