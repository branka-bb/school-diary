package com.final_project.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.final_project.dto.CreateAdminDTO;
import com.final_project.dto.UpdateAdminDTO;
import com.final_project.entities.AdminEntity;
import com.final_project.entities.Role;
import com.final_project.repositories.AdminRepository;

@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	public AdminRepository adminRepository;
	
	@Override
	public AdminEntity CreateAdmin(CreateAdminDTO newAdmin) {
		AdminEntity admin = new AdminEntity();
		admin.setPassword(newAdmin.getPassword());
		admin.setFirstName(newAdmin.getFirstName());
		admin.setLastName(newAdmin.getLastName());
		admin.setUsername(newAdmin.getUsername());
		admin.setRole(Role.ROLE_ADMIN);
		adminRepository.save(admin);
		
		return admin;
	}
	
	@Override
	public Iterable<AdminEntity> GetAll() {
		return adminRepository.findAll();
	}
	
	
	@Override
	public AdminEntity GetById(int id) {
		return adminRepository.findById(id).get();
	}
	

	@Override public AdminEntity GetByUsername(String username) {
		return adminRepository.findByUsername(username);
	}
	

	
	@Override
	public AdminEntity UpdateAdmin(AdminEntity currentAdmin, UpdateAdminDTO updatedAdmin) {
		if (updatedAdmin.getFirstName() != null) {
			currentAdmin.setFirstName(updatedAdmin.getFirstName());
		}
		if (updatedAdmin.getLastName() != null) {
			currentAdmin.setLastName(updatedAdmin.getLastName());
		}
		if (updatedAdmin.getUsername() != null) {
			currentAdmin.setUsername(updatedAdmin.getUsername());
		}
		return adminRepository.save(currentAdmin);
	}
	
	@Override
	public AdminEntity DeleteAdmin(AdminEntity admin) {
		adminRepository.delete(admin);
		
		return admin;
	}
	
}
