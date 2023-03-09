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
import com.final_project.dto.CreateParentDTO;
import com.final_project.dto.ParentDTO;
import com.final_project.dto.UpdateParentDTO;
import com.final_project.entities.ParentEntity;
import com.final_project.services.ParentService;
import com.final_project.utils.RESTError;

@RestController
@RequestMapping(value = "/api/v1/diary/parents")
public class ParentController {

	
	@Autowired
	public ParentService parentService;
	
	// CREATE NEW PARENT
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> createParent(@RequestBody CreateParentDTO newParent) {
		ParentEntity parent = parentService.GetByUsername(newParent.getUsername());
		
		if (parent != null) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Parent with that username already exists."), HttpStatus.BAD_REQUEST);
		}
		
		if (!newParent.getPassword().equals(newParent.getConfirmPassword())) {
			return new ResponseEntity<RESTError>(new RESTError(2, "Passwords do not match."), HttpStatus.BAD_REQUEST);
		}
		
		parent = parentService.CreateParent(newParent);

		ParentDTO parentDTO = new ParentDTO(parent);

		return new ResponseEntity<ParentDTO>(parentDTO, HttpStatus.OK);
	}
	
	
	// GET ALL PARENTS
	@RequestMapping(method = RequestMethod.GET)
	public ResponseEntity<?> getAll() {
		Iterable<ParentEntity> parents = parentService.GetAll();

		List<ParentDTO> parentsReturn = new ArrayList<ParentDTO>();
		for (ParentEntity parent : parents) {
			parentsReturn.add(new ParentDTO(parent));
		}
		return new ResponseEntity<Iterable<ParentDTO>>(parentsReturn, HttpStatus.OK);
	}
	
		// GET BY ID
		@RequestMapping(method = RequestMethod.GET, path = "/{id}")
		public ResponseEntity<?> getById(@PathVariable Integer id) {
			Optional<ParentEntity> optionalParent = parentService.GetById(id);

			if (optionalParent.isEmpty()) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
			}
			
			ParentEntity parent = optionalParent.get();

			ParentDTO parentDTO = new ParentDTO(parent);
			return new ResponseEntity<ParentDTO>(parentDTO, HttpStatus.OK);
		}
		
		// UPDATE PARENT
		@RequestMapping(method = RequestMethod.PUT, path = "/{id}")
		public ResponseEntity<?> updateAdmin(@PathVariable Integer id, @RequestBody UpdateParentDTO updatedParent) {
			if (!id.equals(updatedParent.getId())) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Ids do not match."), HttpStatus.BAD_REQUEST);
			}
			
			Optional<ParentEntity> optionalParent = parentService.GetById(id);
			
			if (optionalParent.isEmpty()) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
			}
			
			ParentEntity currentParent = optionalParent.get();
			
			currentParent = parentService.UpdateParent(currentParent, updatedParent);
			ParentDTO parentDTO = new ParentDTO(currentParent);
			return new ResponseEntity<ParentDTO>(parentDTO, HttpStatus.OK);
		}

		// DELETE PARENT
		@RequestMapping(method = RequestMethod.DELETE, path = "/{id}")
		public ResponseEntity<?> deleteParent(@PathVariable Integer id) {
			Optional<ParentEntity> optionalParent = parentService.GetById(id);

			if (optionalParent.isEmpty()) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
			}
			
			ParentEntity parent = optionalParent.get();
			ParentDTO parentDTO = new ParentDTO(parent);
			parent = parentService.DeleteParent(parent);
			
					
			return new ResponseEntity<ParentDTO>(parentDTO, HttpStatus.OK);
		}
		

}
