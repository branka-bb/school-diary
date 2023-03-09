package com.final_project.dto;

import com.final_project.entities.AdminEntity;
import com.final_project.entities.Role;

public class AdminDTO {
	
	private Integer id;

	private String firstName;
	
	private String lastName;

	private String username;
	
	private Role role;

	/**
	 * 
	 */
	public AdminDTO() {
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
	public AdminDTO(Integer id, String firstName, String lastName, String username, Role role) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
		this.role = role;
	}
	
	public AdminDTO(AdminEntity admin) {
		super();
		this.id = admin.getId();
		this.firstName = admin.getFirstName();
		this.lastName = admin.getLastName();
		this.username = admin.getUsername();
		this.role = admin.getRole();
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
