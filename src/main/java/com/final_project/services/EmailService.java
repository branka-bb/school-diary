package com.final_project.services;

import org.springframework.mail.SimpleMailMessage;



public interface EmailService {

	
	public void sendSimpleMessage(SimpleMailMessage message);
	

	
}
