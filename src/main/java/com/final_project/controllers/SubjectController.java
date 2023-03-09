package com.final_project.controllers;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.final_project.dto.AdminDTO;
import com.final_project.dto.CreateAdminDTO;
import com.final_project.dto.CreateSubjectDTO;
import com.final_project.entities.AdminEntity;
import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.services.SubjectService;
import com.final_project.utils.RESTError;

@RestController
@RequestMapping(value = "/api/v1/diary/subjects")
public class SubjectController {

	public SubjectService subjectService;
	
	// ADD NEW SUBJECTS
	/*
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> createSubject( @RequestBody CreateSubjectDTO newSubject) {
		SchoolClassSubjectEntity classSubject = subjectService.GetByUsername(newSubject.getUsername());
		//SubjectEntity.name
		
		if (classSubject != null) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Subject with that username already exists."),
					HttpStatus.BAD_REQUEST);
		}

		classSubject = subjectService.CreateSubject(newSubject);

		SubjDTO adminDTO = new AdminDTO(classSubject);

		return new ResponseEntity<AdminDTO>(adminDTO, HttpStatus.OK);
	}
	*/
	
	
}
