package com.final_project.controllers;

import java.io.FileNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.final_project.services.FileService;

@RestController
@RequestMapping(value = "/api/v1/diary/files")
public class FileController {

	@Autowired
	FileService fileService;
	
	private final Logger logger = (Logger) LoggerFactory.getLogger(this.getClass());
	
	@RequestMapping(method = RequestMethod.GET, path = "/logs")
	public ResponseEntity<?> GetLogFile() {
		
		try {
			InputStreamResource stream = fileService.getLogFile();
			
			return ResponseEntity.ok()
					.header("Content-Disposition", "attachment")
					.header("filename", "diary-log.txt")
					.contentType(MediaType.TEXT_PLAIN)
					.body(stream);
		} catch (FileNotFoundException ex) {
			logger.error("Could not find the logger file");
			return new ResponseEntity<String>("Could not find the log file.", HttpStatus.NOT_FOUND);
		}
	}
}
