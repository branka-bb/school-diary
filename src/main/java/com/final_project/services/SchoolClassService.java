package com.final_project.services;

import java.util.Optional;

import com.final_project.entities.SchoolClassEntity;

public interface SchoolClassService {

	public Optional<SchoolClassEntity> getById(Integer id);
}
