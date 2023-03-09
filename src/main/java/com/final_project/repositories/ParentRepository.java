package com.final_project.repositories;

import org.springframework.data.repository.CrudRepository;

import com.final_project.entities.ParentEntity;

public interface ParentRepository extends CrudRepository<ParentEntity, Integer> {

	ParentEntity findByUsername(String username);
}
