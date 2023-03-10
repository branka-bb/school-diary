package com.final_project.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailServiceImpl implements EmailService{

	
	@Autowired
	public JavaMailSender emailSender;

	
	
	@Override
	public void sendSimpleMessage(SimpleMailMessage message) {
		emailSender.send(message);
	}

}
