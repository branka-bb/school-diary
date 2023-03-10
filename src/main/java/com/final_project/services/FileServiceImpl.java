package com.final_project.services;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.springframework.core.io.InputStreamResource;
import org.springframework.stereotype.Service;

@Service
public class FileServiceImpl implements FileService {
	
	@Override
	public InputStreamResource getLogFile() throws FileNotFoundException {
		String filePath = System.getProperty("user.dir") + "\\logs\\spring-boot-logging.log";
		File file = new File(filePath);
		
		return new InputStreamResource(new FileInputStream(file)); 
	}
}
