package com.final_project.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.final_project.dto.EmailDTO;
import com.final_project.services.EmailService;



@RestController
@RequestMapping(path = "api/v1/email")
public class EmailController {
	
	@Autowired 
	private EmailService emailService;

	@RequestMapping(method = RequestMethod.POST, value = "/simple")
	public String sendSimpleMailMessage(@RequestBody EmailDTO emailDTO) {
		// 1. checkt if emailDTO is valid
		if (emailDTO.getTo() == null || emailDTO.getTo().equals("")) {
			return "Please provide a value for TO";
		}
		if (emailDTO.getSubject() == null || emailDTO.getSubject().equals("")) {
			return "Please provide a value for SUBJECT";
		}
		if (emailDTO.getText() == null || emailDTO.getText().equals("")) {
			return "Please provide a value for TEXT";
		}

		// 2. if check is OK, send the email
		emailService.sendSimpleMessage(emailDTO);
		// 3. return a success message
		return "Your mail has been sent!";
	}
}
