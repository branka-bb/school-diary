package com.final_project.dto;

import com.final_project.entities.Role;
import com.final_project.entities.TeacherEntity;

public class TeacherDTO {

	private Integer id;

	private String firstName;

	private String lastName;

	private String username;
	
	private Role role;
	
	//private List<SchoolClassSubjectEntity> teacherSubjects = new ArrayList<>();


	/**
	 * 
	 */
	public TeacherDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param firstName
	 * @param lastName
	 * @param username
	 * @param role
	 */
	public TeacherDTO(Integer id, String firstName, String lastName, String username, Role role) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
		this.role = role;
	}

	public TeacherDTO(TeacherEntity teacher) {
		super();
		this.id = teacher.getId();
		this.firstName = teacher.getFirstName();
		this.lastName = teacher.getLastName();
		this.username = teacher.getUsername();
		this.role = teacher.getRole();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	

	
	
}
