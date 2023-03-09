package com.final_project.dto;

import com.final_project.entities.SchoolClassEntity;
import com.final_project.entities.SubjectEntity;
import com.final_project.entities.TeacherEntity;

public class CreateSubjectDTO {

	private Integer weeklyHours;
	
	private Integer schoolClassId;
	
	private Integer subjectId;
	
	private Integer teacherId;

	/**
	 * 
	 */
	public CreateSubjectDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param weeklyHours
	 * @param schoolClassId
	 * @param subjectId
	 * @param teacherId
	 */
	public CreateSubjectDTO(Integer weeklyHours, Integer schoolClassId, Integer subjectId, Integer teacherId) {
		super();
		this.weeklyHours = weeklyHours;
		this.schoolClassId = schoolClassId;
		this.subjectId = subjectId;
		this.teacherId = teacherId;
	}

	public Integer getWeeklyHours() {
		return weeklyHours;
	}

	public void setWeeklyHours(Integer weeklyHours) {
		this.weeklyHours = weeklyHours;
	}

	public Integer getSchoolClassId() {
		return schoolClassId;
	}

	public void setSchoolClassId(Integer schoolClassId) {
		this.schoolClassId = schoolClassId;
	}

	public Integer getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(Integer subjectId) {
		this.subjectId = subjectId;
	}

	public Integer getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(Integer teacherId) {
		this.teacherId = teacherId;
	}

	
	
	
	
}
