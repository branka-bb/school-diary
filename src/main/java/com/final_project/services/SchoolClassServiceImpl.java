package com.final_project.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.entities.SchoolClassEntity;
import com.final_project.repositories.SchoolClassRepository;

@Service
public class SchoolClassServiceImpl implements SchoolClassService {

	@Autowired
	SchoolClassRepository schoolClassRepository;
	
	public Optional<SchoolClassEntity> getById(Integer id) {
		return schoolClassRepository.findById(id);
	}
}
