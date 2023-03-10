package com.final_project.dto;

import com.final_project.entities.SchoolClassSubjectEntity;

public class SchoolClassSubjectDTO {


	private Integer id;
	
	private String classSubjectName;
	
	private String teacherName;
	
	private Integer weeklyHours;

	/**
	 * 
	 */
	public SchoolClassSubjectDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param classSubjectName
	 * @param teacherName
	 * @param weeklyHours
	 */
	public SchoolClassSubjectDTO(Integer id, String classSubjectName, String teacherName, Integer weeklyHours) {
		super();
		this.id = id;
		this.classSubjectName = classSubjectName;
		this.teacherName = teacherName;
		this.weeklyHours = weeklyHours;
	}
	
	public SchoolClassSubjectDTO(SchoolClassSubjectEntity schoolClassSubject) {
		super();
		this.id = schoolClassSubject.getId();
		this.classSubjectName = schoolClassSubject.getSubject().getName() + " " + schoolClassSubject.getSchoolClass().getGrade() + 
				schoolClassSubject.getSchoolClass().getName();
		this.teacherName = schoolClassSubject.getTeacher().getFirstName() + " " + schoolClassSubject.getTeacher().getLastName();
		this.weeklyHours = schoolClassSubject.getWeeklyHours();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getClassSubjectName() {
		return classSubjectName;
	}

	public void setClassSubjectName(String classSubjectName) {
		this.classSubjectName = classSubjectName;
	}

	public String getTeacherName() {
		return teacherName;
	}

	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}

	public Integer getWeeklyHours() {
		return weeklyHours;
	}

	public void setWeeklyHours(Integer weeklyHours) {
		this.weeklyHours = weeklyHours;
	}
	
	
	
}
