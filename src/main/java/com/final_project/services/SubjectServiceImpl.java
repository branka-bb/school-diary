package com.final_project.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.entities.SubjectEntity;
import com.final_project.repositories.SubjectRepository;

@Service
public class SubjectServiceImpl implements SubjectService {

	@Autowired
	public SubjectRepository subjectRepository;
	
	public Optional<SubjectEntity> getById(Integer id) {
		return subjectRepository.findById(id);
	}
}
