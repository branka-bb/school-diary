package com.final_project.services;

import java.util.Optional;

import com.final_project.dto.CreateParentDTO;
import com.final_project.dto.UpdateParentDTO;
import com.final_project.entities.ParentEntity;

public interface ParentService {

	public ParentEntity createParent(CreateParentDTO newParent);
	public Iterable<ParentEntity> getAll();
	public Optional<ParentEntity> getById(int id);
	public ParentEntity getByUsername(String username);
	public ParentEntity updateParent(ParentEntity currentParent, UpdateParentDTO updatedParent);
	public ParentEntity deleteParent(ParentEntity parent);
	
	
}
