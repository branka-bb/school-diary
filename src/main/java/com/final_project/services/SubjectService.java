package com.final_project.services;

import java.util.Optional;

import com.final_project.entities.SubjectEntity;

public interface SubjectService {

	public Optional<SubjectEntity> getById(Integer id);
}
