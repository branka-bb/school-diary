package com.final_project.services;

import com.final_project.dto.CreateAdminDTO;
import com.final_project.dto.UpdateAdminDTO;
import com.final_project.entities.AdminEntity;

public interface AdminService {
	
	
	public AdminEntity CreateAdmin(CreateAdminDTO newAdmin);
	public Iterable<AdminEntity> GetAll();
	public AdminEntity GetById(int id);
	public AdminEntity GetByUsername(String username);
	public AdminEntity UpdateAdmin(AdminEntity currentAdmin, UpdateAdminDTO updatedAdmin);
	public AdminEntity DeleteAdmin(AdminEntity admin);
	




}
