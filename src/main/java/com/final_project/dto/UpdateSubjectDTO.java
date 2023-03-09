package com.final_project.dto;

import com.final_project.entities.SchoolClassEntity;
import com.final_project.entities.SubjectEntity;
import com.final_project.entities.TeacherEntity;

public class UpdateSubjectDTO {

	private Integer id;
	
	private Integer weeklyHours;
	
	private SchoolClassEntity schoolClass;
	
	private SubjectEntity subject;
	
	private TeacherEntity teacher;

	/**
	 * 
	 */
	public UpdateSubjectDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param weeklyHours
	 * @param schoolClass
	 * @param subject
	 * @param teacher
	 */
	public UpdateSubjectDTO(Integer id, Integer weeklyHours, SchoolClassEntity schoolClass, SubjectEntity subject,
			TeacherEntity teacher) {
		super();
		this.id = id;
		this.weeklyHours = weeklyHours;
		this.schoolClass = schoolClass;
		this.subject = subject;
		this.teacher = teacher;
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
	
	
	
	
}
