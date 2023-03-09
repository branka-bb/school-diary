package com.final_project.dto;


import com.final_project.entities.ParentEntity;
import com.final_project.entities.Role;
public class ParentDTO {

	
	private Integer id;

	private String firstName;

	private String lastName;

	private String username;
	
	private Role role;
	
	private String email;

	/**
	 * 
	 */
	public ParentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param firstName
	 * @param lastName
	 * @param username
	 * @param role
	 * @param email
	 */
	public ParentDTO(Integer id, String firstName, String lastName, String username, Role role, String email) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
		this.role = role;
		this.email = email;
	}
	
	public ParentDTO(ParentEntity parent) {
		super();
		this.id = parent.getId();
		this.firstName = parent.getFirstName();
		this.lastName = parent.getLastName();
		this.username = parent.getUsername();
		this.role = parent.getRole();
		this.email = parent.getEmail();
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
	
}
