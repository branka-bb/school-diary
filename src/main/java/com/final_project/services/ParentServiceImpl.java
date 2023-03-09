package com.final_project.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.dto.CreateParentDTO;
import com.final_project.dto.UpdateParentDTO;
import com.final_project.entities.ParentEntity;
import com.final_project.entities.Role;
import com.final_project.repositories.ParentRepository;

@Service
public class ParentServiceImpl implements ParentService{

	
	@Autowired
	public ParentRepository parentRepository;
	
	
	
	@Override
	public ParentEntity CreateParent(CreateParentDTO newParent) {
		ParentEntity parent = new ParentEntity();
		parent.setPassword(newParent.getPassword());
		parent.setFirstName(newParent.getFirstName());
		parent.setLastName(newParent.getLastName());
		parent.setUsername(newParent.getUsername());
		parent.setRole(Role.ROLE_PARENT);
		parent.setEmail(newParent.getEmail());
		parentRepository.save(parent);
		
		return parent;
	}

	@Override
	public Iterable<ParentEntity> GetAll() {
		return parentRepository.findAll();
	}
	
	
	@Override
	public Optional<ParentEntity> GetById(int id) {
		return parentRepository.findById(id);
	}

	@Override
	public ParentEntity GetByUsername(String username) {
		return parentRepository.findByUsername(username);
	}

	

	@Override
	public ParentEntity UpdateParent(ParentEntity currentParent, UpdateParentDTO updatedParent) {
		if (updatedParent.getFirstName() != null) {
			currentParent.setFirstName(updatedParent.getFirstName());
		}
		if (updatedParent.getLastName() != null) {
			currentParent.setLastName(updatedParent.getLastName());
		}
		if (updatedParent.getUsername() != null) {
			currentParent.setUsername(updatedParent.getUsername());
		}
		if (updatedParent.getEmail() != null) {
			currentParent.setEmail(updatedParent.getEmail());
		}
		return parentRepository.save(currentParent);
	}

	
	@Override
	public ParentEntity DeleteParent(ParentEntity parent) {
		parentRepository.delete(parent);

		return parent;
	}
	
	
	
}
