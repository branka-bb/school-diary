package com.final_project.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class CreateAdminDTO {
	
	@NotNull(message = "Password must be provided.")
	@Size(min=5, max=20, message = "Password must be between {min} and {max} characters long.")
	private String password;
	
	@NotNull(message = "Password must be provided.")
	@Size(min=5, max=20, message = "Password must be between {min} and {max} characters long.")
	private String confirmPassword;

	@NotNull(message = "First name must be provided.")
	@Size(min=2, max=30, message = "First name must be between {min} and {max} characters long.")
	private String firstName;

	@NotNull(message = "Last name must be provided.")
	@Size(min=2, max=30, message = "Last name must be between {min} and {max} characters long.")
	private String lastName;

	@NotNull(message = "Username must be provided.")
	@Size(min=5, max=20, message = "Username must be between {min} and {max} characters long.")
	private String username;

	/**
	 * 
	 */
	public CreateAdminDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param password
	 * @param confirmPassword
	 * @param firstName
	 * @param lastName
	 * @param username
	 */
	public CreateAdminDTO(String password, String confirmPassword, String firstName, String lastName, String username) {
		super();
		this.password = password;
		this.confirmPassword = confirmPassword;
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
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

	
	
}
