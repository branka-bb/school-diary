package com.final_project.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.final_project.dto.EmailDTO;

@Service
public class EmailServiceImpl implements EmailService{

	
	@Autowired
	public JavaMailSender emailSender;

	
	
	@Override
	public void sendSimpleMessage(EmailDTO emailDTO) {
		// 1. create a new message
		SimpleMailMessage message = new SimpleMailMessage();
		// 2. set to, subject, text of created message
		message.setTo(emailDTO.getTo());
		message.setSubject(emailDTO.getSubject());
		message.setText(emailDTO.getText());
		// 3. send the message
		emailSender.send(message);
	}

}
