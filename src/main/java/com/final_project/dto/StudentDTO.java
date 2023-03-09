package com.final_project.dto;

import com.final_project.entities.Role;
import com.final_project.entities.StudentEntity;

public class StudentDTO {

	private Integer id;

	private String firstName;

	private String lastName;

	private String username;
	
	private Role role;
	
	private Integer parentId;
	
	private Integer classId;
	

	/**
	 * 
	 */
	public StudentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param firstName
	 * @param lastName
	 * @param username
	 * @param role
	 * @param className
	 * @param parentName
	 */
	public StudentDTO(Integer id, String firstName, String lastName, String username, Role role,
			Integer classId, Integer parentId) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
		this.role = role;
		this.classId = classId;
		this.parentId = parentId;
	}
	
	public StudentDTO(StudentEntity student) {
		super();
		this.id = student.getId();
		this.firstName = student.getFirstName();
		this.lastName = student.getLastName();
		this.username = student.getUsername();
		this.role = student.getRole();
		this.classId = student.getSchoolClass() != null ? student.getSchoolClass().getId() : null;
		this.parentId = student.getParent() != null ? student.getParent().getId() : null;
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

	public Integer getParentId() {
		return parentId;
	}

	public void setParentId(Integer parentId) {
		this.parentId = parentId;
	}

	public Integer getClassId() {
		return classId;
	}

	public void setClassId(Integer classId) {
		this.classId = classId;
	}


	
	
}
