package com.final_project.services;

import com.final_project.dto.CreateAdminDTO;
import com.final_project.dto.UpdateAdminDTO;
import com.final_project.entities.AdminEntity;

public interface AdminService {
	
	
	public AdminEntity createAdmin(CreateAdminDTO newAdmin);
	public Iterable<AdminEntity> getAll();
	public AdminEntity getById(int id);
	public AdminEntity getByUsername(String username);
	public AdminEntity updateAdmin(AdminEntity currentAdmin, UpdateAdminDTO updatedAdmin);
	public AdminEntity deleteAdmin(AdminEntity admin);
	




}
