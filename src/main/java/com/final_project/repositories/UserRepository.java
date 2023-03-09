package com.final_project.repositories;

import org.springframework.data.repository.CrudRepository;

import com.final_project.entities.UserEntity;


public interface UserRepository extends CrudRepository<UserEntity, Integer>{

}
