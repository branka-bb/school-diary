package com.final_project.entities;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@JsonIgnoreProperties({ "handler", "hibernateLazyInitializer" })
public class ParentEntity extends UserEntity {

	
	@JsonIgnore
	@OneToMany(mappedBy = "parent", fetch = FetchType.LAZY, cascade = {CascadeType.REFRESH })
	private List<StudentEntity> children = new ArrayList<>();
	
	@Column(name = "email")
	@NotNull(message = "Email must be provided.")
	@Pattern(regexp = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$",
	message="Email is not valid.")
	private String email;

	/**
	 * 
	 */
	public ParentEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param password
	 * @param firstName
	 * @param lastName
	 * @param username
	 * @param role
	 */
	public ParentEntity(Integer id, String password, String firstName, String lastName, String username) {
		super(id, password, firstName, lastName, username);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param children
	 * @param email
	 */
	public ParentEntity(List<StudentEntity> children, String email) {
		super();
		this.children = children;
		this.email = email;
	}

	public List<StudentEntity> getChildren() {
		return children;
	}

	public void setChildren(List<StudentEntity> children) {
		this.children = children;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
	
}