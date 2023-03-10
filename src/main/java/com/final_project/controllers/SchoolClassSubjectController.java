package com.final_project.controllers;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.final_project.dto.CreateSchoolClassSubjectDTO;
import com.final_project.dto.SchoolClassSubjectDTO;
import com.final_project.dto.UpdateSchoolClassSubjectDTO;
import com.final_project.entities.SchoolClassEntity;
import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.entities.SubjectEntity;
import com.final_project.entities.TeacherEntity;
import com.final_project.services.SchoolClassService;
import com.final_project.services.SchoolClassSubjectService;
import com.final_project.services.SubjectService;
import com.final_project.services.TeacherService;
import com.final_project.utils.RESTError;

@RestController
@RequestMapping(value = "/api/v1/diary/schoolsubjects")
public class SchoolClassSubjectController {

	@Autowired
	public SchoolClassSubjectService schoolClassSubjectService;
	
	@Autowired
	public SchoolClassService schoolClassService;
	
	@Autowired
	public SubjectService subjectService;
	
	@Autowired
	public TeacherService teacherService;
	
	private final Logger logger = (Logger) LoggerFactory.getLogger(this.getClass());
	
	// CREATE NEW SUBJECT
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> createSubject(@RequestBody CreateSchoolClassSubjectDTO newSubject) {
		logger.info("Started creating SchoolClassSubject.");
		Optional<SchoolClassSubjectEntity> optClassSubject = schoolClassSubjectService
				.getBySchoolClassIdAndSubjectId(newSubject.getSchoolClassId(), newSubject.getSubjectId());

		if (!optClassSubject.isEmpty()) {
			logger.error("SchoolClassSubject for id " + newSubject.getSchoolClassId() + " already exists.");
			return new ResponseEntity<RESTError>(
					new RESTError(1, "ClassSubject for that class and subject alreayd exists."),
					HttpStatus.BAD_REQUEST);
		}

		// da li ima tog predmeta
		Optional<SubjectEntity> optSubject = subjectService.getById(newSubject.getSubjectId());
		if (optSubject.isEmpty()) {
			logger.error("Missing subject for id " + newSubject.getSubjectId());
			return new ResponseEntity<RESTError>(new RESTError(2, "Subject with that id does not exist."),
					HttpStatus.BAD_REQUEST);
		}

		// provjeri da li ima tog razreda i odeljenja
		Optional<SchoolClassEntity> optSchoolClass = schoolClassService.getById(newSubject.getSchoolClassId());
		if (optSchoolClass.isEmpty()) {
			logger.error("Missing SchoolClass for id " + newSubject.getSchoolClassId());
			return new ResponseEntity<RESTError>(new RESTError(3, "SchoolClass with that id does not exist."),
					HttpStatus.BAD_REQUEST);
		}

		SchoolClassSubjectEntity classSubject = schoolClassSubjectService.createSubject(newSubject, optSubject.get(),
				optSchoolClass.get());

		SchoolClassSubjectDTO schoolClassSubjectDTO = new SchoolClassSubjectDTO(classSubject);

		logger.info("Finished creating subject.");
		return new ResponseEntity<SchoolClassSubjectDTO>(schoolClassSubjectDTO, HttpStatus.OK);
	}
	
	// UPDATE SUBJECTS
	@RequestMapping(method = RequestMethod.PUT, path = "/{id}")
	public ResponseEntity<?> updateSubject(@RequestBody UpdateSchoolClassSubjectDTO newSubject, @RequestParam Integer id) {
		logger.info("Started updating subject.");
		if (!id.equals(newSubject.getId())) {
			logger.error("Id doesn't mach with subject id - " + newSubject.getId());
			return new ResponseEntity<RESTError>(
					new RESTError(1, "Ids do not match."), HttpStatus.BAD_REQUEST);
		}
		Optional<SchoolClassSubjectEntity> optClassSubject = schoolClassSubjectService.getById(id);

		if (optClassSubject.isEmpty()) {
			logger.error("ClassSubject with id =" + newSubject.getId() + " cannot be found.");
			return new ResponseEntity<RESTError>(
					new RESTError(2, "ClassSubject with that id cannot be found."),
					HttpStatus.NOT_FOUND);
		}

		SchoolClassSubjectEntity classSubject = optClassSubject.get();
		classSubject = schoolClassSubjectService.updateSubject(classSubject, newSubject);

		SchoolClassSubjectDTO schoolClassSubjectDTO = new SchoolClassSubjectDTO(classSubject);
		
		logger.info("Finished updating subject.");
		return new ResponseEntity<SchoolClassSubjectDTO>(schoolClassSubjectDTO, HttpStatus.OK);
	}
	
	
	// SET TEACHER FOR SCHOOL CLASS SUBJECT
	@RequestMapping(method = RequestMethod.PUT, path = "/{schoolClassSubjectId}/teacher/{teacherId}")
	public ResponseEntity<?> setTeacherForSchoolClassSubject(@PathVariable Integer schoolClassSubjectId, @PathVariable Integer teacherId) {
		logger.info("Started setting teacher for SchoolClassSubject.");
		//proveriti da li postoji taj subject
		Optional<SchoolClassSubjectEntity> optClassSubject = schoolClassSubjectService.getById(schoolClassSubjectId);

		if (optClassSubject.isEmpty()) {
			logger.error("Missing ClassSubject for id - " + schoolClassSubjectId );
			return new ResponseEntity<RESTError>(
					new RESTError(1, "SchoolClassSubject with that id cannot be found."), HttpStatus.NOT_FOUND);
		}
		SchoolClassSubjectEntity classSubject = optClassSubject.get();
		// da li ima teachera
		if (classSubject.getTeacher() != null) {
			if (optClassSubject.isEmpty()) {
				logger.error("SchoolClassSubject with id - " + schoolClassSubjectId + " has a teacher assigned.");
				return new ResponseEntity<RESTError>(
						new RESTError(2, "That ClassSubject has a teacher assigned."), HttpStatus.BAD_REQUEST);
			}
		}
		
		// da li postoji teacher
		Optional<TeacherEntity> optTeacher = teacherService.getById(teacherId);
		if (optTeacher.isEmpty()) {
			logger.error("Missing teacher with id - " + teacherId);
			return new ResponseEntity<RESTError>(
					new RESTError(3, "Teacher with that id cannot be found."), HttpStatus.NOT_FOUND);
		}

		classSubject = schoolClassSubjectService.setTeacher(classSubject, optTeacher.get());
		logger.info("Finished setting teacher for SchoolClassSubject.");
		return new ResponseEntity<String>("Succesfully added teacher to school class subject.", HttpStatus.OK);
	}
}
