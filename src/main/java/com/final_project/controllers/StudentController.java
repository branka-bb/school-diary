package com.final_project.controllers;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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
import com.final_project.dto.CreateStudentDTO;
import com.final_project.dto.MarkDTO;
import com.final_project.dto.RateStudentDTO;
import com.final_project.dto.StudentDTO;
import com.final_project.dto.UpdateStudentDTO;
import com.final_project.entities.MarkEntity;
import com.final_project.entities.MarkValue;
import com.final_project.entities.ParentEntity;
import com.final_project.entities.SchoolClassSubjectEntity;
import com.final_project.entities.Semestar;
import com.final_project.entities.StudentEntity;
import com.final_project.entities.TeacherEntity;
import com.final_project.services.MarkService;
import com.final_project.services.ParentService;
import com.final_project.services.StudentService;
import com.final_project.services.SubjectService;
import com.final_project.services.TeacherService;
import com.final_project.utils.RESTError;

@RestController
@RequestMapping(value = "/api/v1/diary/students")
public class StudentController {

	@Autowired
	public TeacherService teacherService;
	
	@Autowired
	public StudentService studentService;
	
	@Autowired
	public SubjectService subjectService;
	
	@Autowired
	public MarkService markService;
	
	@Autowired
	public ParentService parentService;
	
	private final Logger logger = (Logger) LoggerFactory.getLogger(this.getClass());
	

	// ADD NEW STUDENT
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> createStudent(@RequestBody CreateStudentDTO newStudent) {
		StudentEntity student = studentService.GetByUsername(newStudent.getUsername());

		if (student != null) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Student with that username already exists."),
					HttpStatus.BAD_REQUEST);
		}
		
		if (!newStudent.getPassword().equals(newStudent.getConfirmPassword())) {
			return new ResponseEntity<RESTError>(new RESTError(2, "Passwords do not match."), HttpStatus.BAD_REQUEST);
		}

		student = studentService.CreateStudent(newStudent);

		StudentDTO studentDTO = new StudentDTO(student);

		return new ResponseEntity<StudentDTO>(studentDTO, HttpStatus.OK);
	}
	
	
	
	// GET ALL STUDENTS
	@RequestMapping(method = RequestMethod.GET)
	public ResponseEntity<?> getAll() {
		Iterable<StudentEntity> students = studentService.GetAll();

		List<StudentDTO> studentsReturn = new ArrayList<StudentDTO>();
		for (StudentEntity student : students) {
			studentsReturn.add(new StudentDTO(student));
		}
		return new ResponseEntity<Iterable<StudentDTO>>(studentsReturn, HttpStatus.OK);
	}
	
	// GET BY ID
	@RequestMapping(method = RequestMethod.GET, path = "/{id}")
	public ResponseEntity<?> getById(@PathVariable Integer id) {
		Optional<StudentEntity> optionalStudent = studentService.GetById(id);
		if (optionalStudent.isEmpty()) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
		}
		StudentEntity student = optionalStudent.get();

		StudentDTO studentDTO = new StudentDTO(student);
		return new ResponseEntity<StudentDTO>(studentDTO, HttpStatus.OK);
	}
		
		
	
	// UPDATE STUDENT
	@RequestMapping(method = RequestMethod.PUT, path = "/{id}")
	public ResponseEntity<?> updateStudent(@PathVariable Integer id, @RequestBody UpdateStudentDTO updatedStudent) {
		if (!id.equals(updatedStudent.getId())) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Ids do not match."), HttpStatus.BAD_REQUEST);
		}

		Optional<StudentEntity> optionalStudent = studentService.GetById(updatedStudent.getId());
		if (optionalStudent.isEmpty()) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."),
					HttpStatus.NOT_FOUND);
		}
		StudentEntity currentStudent = optionalStudent.get();

		currentStudent = studentService.UpdateStudent(currentStudent, updatedStudent);
		StudentDTO studentDTO = new StudentDTO(currentStudent);
		return new ResponseEntity<StudentDTO>(studentDTO, HttpStatus.OK);
	}
	
	// DELETE STUDENT
	@RequestMapping(method = RequestMethod.DELETE, path = "/{id}")
	public ResponseEntity<?> deleteStudent(@PathVariable Integer id) {
		Optional<StudentEntity> optionalStudent = studentService.GetById(id);
		if (optionalStudent.isEmpty()) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."),
					HttpStatus.NOT_FOUND);
		}
		StudentEntity student = optionalStudent.get();

		StudentDTO studentDTO = new StudentDTO(student);
		student = studentService.DeleteStudent(student);
		

		return new ResponseEntity<StudentDTO>(studentDTO, HttpStatus.OK);
	}
	
	
	//RATE STUDENT
	@RequestMapping(method = RequestMethod.POST, path = "mark")
	public ResponseEntity<?> rateStudent(@RequestBody RateStudentDTO rateStudentDto) {
		logger.info("Started rating student.");
		Optional<StudentEntity> optionalStudent = studentService.GetById(rateStudentDto.getStudentId());
		if (optionalStudent.isEmpty()) {
			logger.error("Missing student for id " + rateStudentDto.getStudentId());
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find student with that id."),
					HttpStatus.NOT_FOUND);
		}
		StudentEntity student = optionalStudent.get();

		Optional<TeacherEntity> optionalTeacher = teacherService.GetById(rateStudentDto.getTeacherId());
		if (optionalTeacher.isEmpty()) {
			logger.error("Missing teacher for id " + rateStudentDto.getStudentId());
			return new ResponseEntity<RESTError>(new RESTError(2, "Could not find teacher with that id."),
					HttpStatus.NOT_FOUND);
		}
		TeacherEntity teacher = optionalTeacher.get();

		Optional<SchoolClassSubjectEntity> optionalSubject = subjectService.GetById(rateStudentDto.getSubjectId());
		if (optionalSubject.isEmpty()) {
			logger.error("Missing subject for id " + rateStudentDto.getSubjectId());
			return new ResponseEntity<RESTError>(new RESTError(3, "Could not find subject with that id."),
					HttpStatus.NOT_FOUND);
		}
		SchoolClassSubjectEntity subject = optionalSubject.get();

		if (!subject.getTeacher().equals(teacher)) {
			logger.error("Teacher with id " + rateStudentDto.getTeacherId() + " does not teach subject with id "
					+ rateStudentDto.getSubjectId());
			return new ResponseEntity<RESTError>(new RESTError(4, "That teacher does not teach specified subject."),
					HttpStatus.NOT_FOUND);
		}

		if (!subject.getSchoolClass().equals(student.getSchoolClass())) {
			logger.error("Student with id " + rateStudentDto.getStudentId() + " does not attend subject with id "
					+ rateStudentDto.getSubjectId());
			return new ResponseEntity<RESTError>(new RESTError(5, "That student does not attend specified subject."),
					HttpStatus.NOT_FOUND);
		}

		MarkEntity mark = new MarkEntity();
		mark.setClassSubject(subject);
		mark.setStudent(student);
		mark.setMarkType(rateStudentDto.getMarkType());
		mark.setSemestar(rateStudentDto.getSemestar());
		mark.setMarkValue(rateStudentDto.getMarkValue());
		mark.setDateOfMark(new Date());

		markService.RateStudent(mark);

		logger.info("Finished rating student.");
		return new ResponseEntity<String>("Student rated succesfully.", HttpStatus.OK);
	}
	
	// CREATE MARK
	@RequestMapping(method = RequestMethod.GET, path = "/{id}/marks")
	public ResponseEntity<?> getMarksByStudentId(@PathVariable Integer id, @RequestParam(required = false) Semestar semestar, @RequestParam(required = false) String subjectName) {

		 Iterable<MarkEntity> marks = markService.GetStudentMarks(id, semestar, subjectName);
		//Iterable<MarkEntity> marks = markService.GetStudentMarks(id);
		List<MarkDTO> markDtos = new ArrayList<MarkDTO>();

		for (MarkEntity mark : marks) {
			MarkDTO markDto = new MarkDTO();
			markDto.setDateOfMark(mark.getDateOfMark());
			markDto.setMarkType(mark.getMarkType());
			markDto.setMarkValue(mark.getMarkValue());
			markDto.setSchooClassSubject(mark.getClassSubject().getName());
			markDto.setSemestar(mark.getSemestar());
			markDto.setStudentName(mark.getStudent().getFirstName() + " " + mark.getStudent().getLastName());
			markDto.setTeacherName(mark.getClassSubject().getTeacher().getFirstName() + " "
					+ mark.getClassSubject().getTeacher().getLastName());

			markDtos.add(markDto);
		}

		return new ResponseEntity<Iterable<MarkDTO>>(markDtos, HttpStatus.OK);
	}
	
	// CHANGE MARK
	@RequestMapping(method = RequestMethod.PUT, path = "/marks/{markId}/{markValue}")
	public ResponseEntity<?> changeMark(@PathVariable Integer markId, @PathVariable MarkValue markValue) {
		
		Optional<MarkEntity> optMark = markService.GetById(markId);
		if (optMark.isEmpty()) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find mark with that id."),
					HttpStatus.NOT_FOUND);
		}
		MarkEntity mark = optMark.get();
		
		markService.UpdateMarkValue(mark, markValue);
		
		return new ResponseEntity<String>("Changed mark value succesfully!", HttpStatus.OK);
	}
	
	
	// SET PARENT TO STUDENT
	@RequestMapping(method = RequestMethod.POST, path = "/{studentId}/parent/{parentId}")
	public ResponseEntity<?> setParentForStudent(@PathVariable Integer studentId, @PathVariable Integer parentId) {
		
		Optional<StudentEntity> optStudent = studentService.GetById(studentId);
		if (optStudent.isEmpty()) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find student with that id."),
					HttpStatus.NOT_FOUND);
		}
		StudentEntity student = optStudent.get();
		
		if (student.getParent() != null) {
			return new ResponseEntity<RESTError>(new RESTError(2, "Cannot change parent for student."),
					HttpStatus.BAD_REQUEST);
		}
		
		Optional<ParentEntity> optParent = parentService.GetById(parentId);
		if (optParent.isEmpty()) {
			return new ResponseEntity<RESTError>(new RESTError(3, "Could not find parent with that id."),
					HttpStatus.NOT_FOUND);
		}
		ParentEntity parent = optParent.get();
		
		student.setParent(parent);
		
		studentService.SetParentForStudent(student, parent);
		
		return new ResponseEntity<String>("Added parent succesfully!", HttpStatus.OK);
	}
	

}
