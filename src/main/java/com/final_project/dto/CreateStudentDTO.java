package com.final_project.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class CreateStudentDTO {
	
	@NotNull(message = "Password must be provided.")
	@Size(min=5, max=20, message = "Password must be between {min} and {max} characters long.")
	private String password;
	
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

	@NotNull(message = "SchoolClassId must be provided.")
	@Min(1)
	private Integer schoolClassId;

	private Integer parentId;

	/**
	 * 
	 */
	public CreateStudentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param password
	 * @param confirmPassword
	 * @param firstName
	 * @param lastName
	 * @param username
	 * @param schoolClassId
	 * @param parentId
	 */
	public CreateStudentDTO(
			@NotNull(message = "Password must be provided.") @Size(min = 5, max = 20, message = "Password must be between {min} and {max} characters long.") String password,
			String confirmPassword,
			@NotNull(message = "First name must be provided.") @Size(min = 2, max = 30, message = "First name must be between {min} and {max} characters long.") String firstName,
			@NotNull(message = "Last name must be provided.") @Size(min = 2, max = 30, message = "Last name must be between {min} and {max} characters long.") String lastName,
			@NotNull(message = "Username must be provided.") @Size(min = 5, max = 20, message = "Username must be between {min} and {max} characters long.") String username,
			Integer schoolClassId, Integer parentId) {
		super();
		this.password = password;
		this.confirmPassword = confirmPassword;
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
		this.schoolClassId = schoolClassId;
		this.parentId = parentId;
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

	public Integer getSchoolClassId() {
		return schoolClassId;
	}

	public void setSchoolClassId(Integer schoolClassId) {
		this.schoolClassId = schoolClassId;
	}

	public Integer getParentId() {
		return parentId;
	}

	public void setParentId(Integer parentId) {
		this.parentId = parentId;
	}

	
	
}
