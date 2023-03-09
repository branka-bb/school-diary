package com.final_project.dto;

import com.final_project.entities.MarkType;
import com.final_project.entities.MarkValue;
import com.final_project.entities.Semestar;

public class RateStudentDTO {
	
	private Integer studentId;
	
	private Integer teacherId;
	
	private Integer subjectId;
	
	private Semestar semestar;
	
	private MarkValue markValue;
	
	private MarkType markType;

	/**
	 * 
	 */
	public RateStudentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param studentId
	 * @param teacherId
	 * @param subjectId
	 * @param semestar
	 * @param markValue
	 * @param markType
	 */
	public RateStudentDTO(Integer studentId, Integer teacherId, Integer subjectId, Semestar semestar,
			MarkValue markValue, MarkType markType) {
		super();
		this.studentId = studentId;
		this.teacherId = teacherId;
		this.subjectId = subjectId;
		this.semestar = semestar;
		this.markValue = markValue;
		this.markType = markType;
	}

	public Integer getStudentId() {
		return studentId;
	}

	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}

	public Integer getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(Integer teacherId) {
		this.teacherId = teacherId;
	}

	public Integer getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(Integer subjectId) {
		this.subjectId = subjectId;
	}

	public Semestar getSemestar() {
		return semestar;
	}

	public void setSemestar(Semestar semestar) {
		this.semestar = semestar;
	}

	public MarkValue getMarkValue() {
		return markValue;
	}

	public void setMarkValue(MarkValue markValue) {
		this.markValue = markValue;
	}

	public MarkType getMarkType() {
		return markType;
	}

	public void setMarkType(MarkType markType) {
		this.markType = markType;
	}


}
