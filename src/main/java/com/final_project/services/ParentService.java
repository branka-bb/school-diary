package com.final_project.services;

import java.util.Optional;

import com.final_project.dto.CreateParentDTO;
import com.final_project.dto.UpdateParentDTO;
import com.final_project.entities.ParentEntity;

public interface ParentService {

	public ParentEntity CreateParent(CreateParentDTO newParent);
	public Iterable<ParentEntity> GetAll();
	public Optional<ParentEntity> GetById(int id);
	public ParentEntity GetByUsername(String username);
	public ParentEntity UpdateParent(ParentEntity currentParent, UpdateParentDTO updatedParent);
	public ParentEntity DeleteParent(ParentEntity parent);
	
	
}
