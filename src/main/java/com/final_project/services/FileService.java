package com.final_project.services;

import java.io.FileNotFoundException;

import org.springframework.core.io.InputStreamResource;

public interface FileService {
	

	public InputStreamResource getLogFile() throws FileNotFoundException;

}
