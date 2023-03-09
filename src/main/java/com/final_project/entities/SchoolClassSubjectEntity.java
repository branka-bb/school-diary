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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "class_subject")
@JsonIgnoreProperties({ "handler", "hibernateLazyInitializer" })
public class SchoolClassSubjectEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "class_subject_id")
	private Integer id;
	@Column(name = "weekly_hour_fund")
	private Integer weeklyHours;
	
	@ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER)
	@JoinColumn(name = "school_class")
	private SchoolClassEntity schoolClass;
	
	@ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER)
	@JoinColumn(name = "subject")
	private SubjectEntity subject;
	
	@ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER)
	@JoinColumn(name = "teacher")
	private TeacherEntity teacher;
	
	@JsonIgnore
	@OneToMany(mappedBy = "classSubject", fetch = FetchType.LAZY, cascade = {CascadeType.REFRESH })
	public List<MarkEntity> marks = new ArrayList<>();

	
	public SchoolClassSubjectEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	public SchoolClassSubjectEntity(Integer id, Integer weeklyHours, SchoolClassEntity schoolClass,
			SubjectEntity subject, TeacherEntity teacher, List<MarkEntity> classSubjectMarks) {
		super();
		this.id = id;
		this.weeklyHours = weeklyHours;
		this.schoolClass = schoolClass;
		this.subject = subject;
		this.teacher = teacher;
		this.marks = classSubjectMarks;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getWeeklyHours() {
		return weeklyHours;
	}

	public void setWeeklyHours(Integer weeklyHours) {
		this.weeklyHours = weeklyHours;
	}

	public SchoolClassEntity getSchoolClass() {
		return schoolClass;
	}

	public void setSchoolClass(SchoolClassEntity schoolClass) {
		this.schoolClass = schoolClass;
	}

	public SubjectEntity getSubject() {
		return subject;
	}

	public void setSubject(SubjectEntity subject) {
		this.subject = subject;
	}

	public TeacherEntity getTeacher() {
		return teacher;
	}

	public void setTeacher(TeacherEntity teacher) {
		this.teacher = teacher;
	}

	public List<MarkEntity> getClassSubjectMarks() {
		return marks;
	}

	public void setClassSubjectMarks(List<MarkEntity> classSubjectMarks) {
		this.marks = classSubjectMarks;
	}

	public String getName() {
		// Matematika III2
		String name = getSubject().getName();
		name += " " + getSchoolClass().getGrade();
		name += getSchoolClass().getName();
		
		return name;
	}
	

	
	
	
}
