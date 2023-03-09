package com.final_project.dto;

import java.util.Date;

import com.final_project.entities.MarkType;
import com.final_project.entities.MarkValue;
import com.final_project.entities.Semestar;

public class MarkDTO {
	
	private Date dateOfMark;
	private Semestar semestar;
	private MarkType markType;
	private MarkValue markValue;
	
	private String studentName;
	private String teacherName;
	private String schooClassSubject;
	/**
	 * 
	 */
	public MarkDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	/**
	 * @param dateOfMark
	 * @param semestar
	 * @param markType
	 * @param markValue
	 * @param studentName
	 * @param teacherName
	 * @param schooClassSubject
	 */
	public MarkDTO(Date dateOfMark, Semestar semestar, MarkType markType, MarkValue markValue, String studentName,
			String teacherName, String schooClassSubject) {
		super();
		this.dateOfMark = dateOfMark;
		this.semestar = semestar;
		this.markType = markType;
		this.markValue = markValue;
		this.studentName = studentName;
		this.teacherName = teacherName;
		this.schooClassSubject = schooClassSubject;
	}
	public Date getDateOfMark() {
		return dateOfMark;
	}
	public void setDateOfMark(Date dateOfMark) {
		this.dateOfMark = dateOfMark;
	}
	public Semestar getSemestar() {
		return semestar;
	}
	public void setSemestar(Semestar semestar) {
		this.semestar = semestar;
	}
	public MarkType getMarkType() {
		return markType;
	}
	public void setMarkType(MarkType markType) {
		this.markType = markType;
	}
	public MarkValue getMarkValue() {
		return markValue;
	}
	public void setMarkValue(MarkValue markValue) {
		this.markValue = markValue;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getTeacherName() {
		return teacherName;
	}
	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}
	public String getSchooClassSubject() {
		return schooClassSubject;
	}
	public void setSchooClassSubject(String schooClassSubject) {
		this.schooClassSubject = schooClassSubject;
	}
	
	
	
}
