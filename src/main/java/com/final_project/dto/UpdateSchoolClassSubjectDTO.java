package com.final_project.dto;

import javax.validation.constraints.NotNull;

public class UpdateSchoolClassSubjectDTO {

	@NotNull(message = "School subject id hours must be provided.")
	private Integer id;
	
	@NotNull(message = "Weekly hours must be provided.")
	private Integer weeklyHours;

	/**
	 * 
	 */
	public UpdateSchoolClassSubjectDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param id
	 * @param weeklyHours
	 */
	public UpdateSchoolClassSubjectDTO(Integer id, Integer weeklyHours) {
		super();
		this.id = id;
		this.weeklyHours = weeklyHours;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getWeeklyHours() {
		return weeklyHours;
	}

	public void setWeeklyHours(Integer weeklyHours) {
		this.weeklyHours = weeklyHours;
	}
	
	
	
}
