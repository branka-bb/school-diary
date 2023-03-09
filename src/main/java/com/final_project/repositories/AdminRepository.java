package com.final_project.repositories;

import org.springframework.data.repository.CrudRepository;

import com.final_project.entities.AdminEntity;

public interface AdminRepository extends CrudRepository<AdminEntity, Integer> {
	
	AdminEntity findByUsername(String username);
}
