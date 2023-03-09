package com.final_project.entities;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@Table(name = "mark")
@JsonIgnoreProperties({ "handler", "hibernateLazyInitializer" })
public class MarkEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "mark_id")
	private Integer id;
	
	@Column(name = "date_od_mark")
	@JsonFormat(
			shape = JsonFormat.Shape.STRING,
			pattern = "dd-MM-yyyy hh:mm:ss")
	private Date dateOfMark;
	
	@NotNull(message = "Semestar must be provided.")
	@Column(name = "mark_semestar")
	private Semestar semestar;
	
	@NotNull(message = "Mark value must be provided.")
	@Column(name = "mark_value")
	private MarkValue markValue;
	
	@NotNull(message = "Mark type must be provided.")
	@Column(name = "mark_type")
	private MarkType markType;
	
	
	
	@ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.LAZY)
	@JoinColumn(name = "student")
	private StudentEntity student;
	
	
	@ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.LAZY)
	@JoinColumn(name = "class_subject")
	private SchoolClassSubjectEntity classSubject;
	
	
	public MarkEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public MarkEntity(Integer id, Date dateOfMark, StudentEntity student, SchoolClassSubjectEntity classSubject,
			Semestar semestar, MarkValue markValue, MarkType markType) {
		super();
		this.id = id;
		this.dateOfMark = dateOfMark;
		this.student = student;
		this.classSubject = classSubject;
		this.semestar = semestar;
		this.markValue = markValue;
		this.markType = markType;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Date getDateOfMark() {
		return dateOfMark;
	}
	public void setDateOfMark(Date dateOfMark) {
		this.dateOfMark = dateOfMark;
	}
	public StudentEntity getStudent() {
		return student;
	}
	public void setStudent(StudentEntity student) {
		this.student = student;
	}
	public SchoolClassSubjectEntity getClassSubject() {
		return classSubject;
	}
	public void setClassSubject(SchoolClassSubjectEntity classSubject) {
		this.classSubject = classSubject;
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
