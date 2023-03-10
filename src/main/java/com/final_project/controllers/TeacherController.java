package com.final_project.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.entities.TeacherEntity;
import com.final_project.dto.CreateTeacherDTO;
import com.final_project.dto.TeacherDTO;
import com.final_project.dto.UpdateTeacherDTO;
import com.final_project.services.SchoolClassSubjectService;
import com.final_project.services.TeacherService;
import com.final_project.utils.RESTError;

@RestController
@RequestMapping(value = "/api/v1/diary/teachers")
public class TeacherController {

	@Autowired
	public TeacherService teacherService;
	
	@Autowired
	public SchoolClassSubjectService schoolClassSubjectService;	
	
	
	// ADD NEW TEACHERS
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> createTeacher(@RequestBody CreateTeacherDTO newTeacher) {
		TeacherEntity teacher = teacherService.getByUsername(newTeacher.getUsername());
		
		if (teacher != null) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Teacher with that username already exists."), HttpStatus.BAD_REQUEST);
		}
		
		if (!newTeacher.getPassword().equals(newTeacher.getConfirmPassword())) {
			return new ResponseEntity<RESTError>(new RESTError(2, "Passwords do not match."), HttpStatus.BAD_REQUEST);
		}
		
		teacher = teacherService.createTeacher(newTeacher);

		TeacherDTO teacherDTO = new TeacherDTO(teacher);

		return new ResponseEntity<TeacherDTO>(teacherDTO, HttpStatus.OK);
	}
	
		// GET ALL TEACHERS
		@RequestMapping(method = RequestMethod.GET)
		public ResponseEntity<?> getAll() {
			Iterable<TeacherEntity> teachers = teacherService.getAll();
			
			List<TeacherDTO> teachersReturn = new ArrayList<TeacherDTO>();
			for (TeacherEntity teacher : teachers) {
				teachersReturn.add(new TeacherDTO(teacher));
			}
			return new ResponseEntity<Iterable<TeacherDTO>>(teachersReturn, HttpStatus.OK);
		}
	
		
		// GET BY ID
		@RequestMapping(method = RequestMethod.GET, path = "/{id}")
		public ResponseEntity<?> getById(@PathVariable Integer id) {
			Optional<TeacherEntity> optionalTeacher = teacherService.getById(id);

			if (optionalTeacher.isEmpty()) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."),
						HttpStatus.NOT_FOUND);
			}
			TeacherEntity teacher = optionalTeacher.get();

			TeacherDTO teacherDTO = new TeacherDTO(teacher);
			return new ResponseEntity<TeacherDTO>(teacherDTO, HttpStatus.OK);
		}
	

		// UPDATE TEACHER
		
		// TODO UpdatedTeacherDTO?
		
		@RequestMapping(method = RequestMethod.PUT, path = "/{id}")
		public ResponseEntity<?> updateTeacher(@PathVariable Integer id, @RequestBody UpdateTeacherDTO updatedTeacher) {
			if (!id.equals(updatedTeacher.getId())) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Ids do not match."), HttpStatus.BAD_REQUEST);
			}
			
			Optional<TeacherEntity> optionalTeacher = teacherService.getById(id);
			if (optionalTeacher.isEmpty()) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
			}
			TeacherEntity currentTeacher = optionalTeacher.get();
			
			currentTeacher = teacherService.updateTeacher(currentTeacher, updatedTeacher);
			TeacherDTO teacherDTO = new TeacherDTO(currentTeacher);
			return new ResponseEntity<TeacherDTO>(teacherDTO, HttpStatus.OK);
		}
		
		// DELETE TEACHER
		@RequestMapping(method = RequestMethod.DELETE, path = "/{id}")
		public ResponseEntity<?> deleteAdmin(@PathVariable Integer id) {
			Optional<TeacherEntity> optionalTeacher = teacherService.getById(id);

			if (optionalTeacher.isEmpty()) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
			}

			TeacherEntity teacher = teacherService.deleteTeacher(optionalTeacher.get());
			TeacherDTO teacherDTO = new TeacherDTO(teacher);
					
			return new ResponseEntity<TeacherDTO>(teacherDTO, HttpStatus.OK);
		}
		
		@RequestMapping(method = RequestMethod.POST, path = "/{id}/subject/{subjectId}")
		//ako ne bude radilo stavi /{id}/subject     (@PathVariable Integer id, @RequestParam Integer subjectId) 
		public ResponseEntity<?> AddSubject(@PathVariable Integer id, @PathVariable Integer subjectId) {
			
			Optional<TeacherEntity> optionalTeacher = teacherService.getById(id);
			if (optionalTeacher.isEmpty()) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Could not find teacher with that id."), HttpStatus.NOT_FOUND);
			}
			TeacherEntity teacher = optionalTeacher.get();
			
			Optional<SchoolClassSubjectEntity> optionalSubject = schoolClassSubjectService.getById(id);
			if (optionalSubject.isEmpty()) {
				return new ResponseEntity<RESTError>(new RESTError(2, "Could not find subject with that id."), HttpStatus.NOT_FOUND);
			}
			SchoolClassSubjectEntity subject = optionalSubject.get();
			
			teacherService.addSubject(teacher, subject);
			return new ResponseEntity<String>("Subject added to teacher succesfully.", HttpStatus.OK);
			
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}
