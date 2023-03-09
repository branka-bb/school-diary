package com.final_project.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.final_project.dto.AdminDTO;
import com.final_project.dto.CreateAdminDTO;
import com.final_project.dto.UpdateAdminDTO;
import com.final_project.entities.AdminEntity;
import com.final_project.services.AdminService;
import com.final_project.utils.RESTError;

@RestController
@RequestMapping(value = "/api/v1/diary/admins")
public class AdminController {

	@Autowired
	public AdminService adminService;

	// ADD NEW ADMINS
	/*provjeri da li postoji admin sa tim username u BP
	 * ako postoji vrati gresku
	 * ako nije vratio gresku kreiraj ga namapiraj na DTO i vrati*/
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> createAdmin(@RequestBody CreateAdminDTO newAdmin) {
		AdminEntity admin = adminService.GetByUsername(newAdmin.getUsername());
		
		if (admin != null) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Admin with that username already exists."), HttpStatus.BAD_REQUEST);
		}
		
		if (!newAdmin.getPassword().equals(newAdmin.getConfirmPassword())) {
			return new ResponseEntity<RESTError>(new RESTError(2, "Passwords do not match."), HttpStatus.BAD_REQUEST);
		}
		
		admin = adminService.CreateAdmin(newAdmin);

		AdminDTO adminDTO = new AdminDTO(admin);

		return new ResponseEntity<AdminDTO>(adminDTO, HttpStatus.OK);
	}

	// GET ALL ADMINS
	/*dobavi mi admine
	 * napravi praznu listu dto-ova
	 * za svakog admina mapiraj ga u dto
	 * vrati sve dto-ove*/
	@RequestMapping(method = RequestMethod.GET)
	public ResponseEntity<?> getAll() {
		Iterable<AdminEntity> admins = adminService.GetAll();
		
		List<AdminDTO> adminsReturn = new ArrayList<AdminDTO>();
		for (AdminEntity admin : admins) {
			adminsReturn.add(new AdminDTO(admin));
		}
		return new ResponseEntity<Iterable<AdminDTO>>(adminsReturn, HttpStatus.OK);
	}

	// GET BY ID
	/*dobavi admina po id
	 * ako ne postoji vrati gresku
	 * ako postoji namapiraj ga na dto i vrati*/
	@RequestMapping(method = RequestMethod.GET, path = "/{id}")
	public ResponseEntity<?> getById(@PathVariable Integer id) {
		AdminEntity admin = adminService.GetById(id);

		if (admin == null) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
		}

		AdminDTO adminDTO = new AdminDTO(admin);
		return new ResponseEntity<AdminDTO>(adminDTO, HttpStatus.OK);
	}

	// UPDATE ADMIN
	//prvo provjera da li jednaki idjevi
	//provjera da li postoji admin sa tim id
	//updejtuj pretvori u dto i vrati
	@RequestMapping(method = RequestMethod.PUT, path = "/{id}")
	public ResponseEntity<?> updateAdmin(@PathVariable Integer id, @RequestBody UpdateAdminDTO updatedAdmin) {
		if (!id.equals(updatedAdmin.getId())) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Ids do not match."), HttpStatus.BAD_REQUEST);
		}
		
		AdminEntity currentAdmin = adminService.GetById(id);
		if (currentAdmin == null) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
		}
		
		//ako nije uneo novi pass
		//ako ta uneta ako je null ili  ne odgovara pass u BP
		/*if (!updatedAdmin.getNewPassword().isEmpty()) {
			if (updatedAdmin.getCurrentPassword() == null || !updatedAdmin.getCurrentPassword().equals(currentAdmin.getPassword())) {
				return new ResponseEntity<RESTError>(new RESTError(1, "Wrong current password."), HttpStatus.BAD_REQUEST);
			}
		}*/
		
		currentAdmin = adminService.UpdateAdmin(currentAdmin, updatedAdmin);
		AdminDTO adminDTO = new AdminDTO(currentAdmin);
		return new ResponseEntity<AdminDTO>(adminDTO, HttpStatus.OK);
	}

	// DELETE ADMIN
	/*dobavi admina po id
	 * ako ne postoji vrati gresku
	 * reci servisu da obrise admina
	 * namapiraj obrisanog admina na dto i vrati ga*/
	@RequestMapping(method = RequestMethod.DELETE, path = "/{id}")
	public ResponseEntity<?> deleteAdmin(@PathVariable Integer id) {
		AdminEntity admin = adminService.GetById(id);

		if (admin == null) {
			return new ResponseEntity<RESTError>(new RESTError(1, "Could not find user with that id."), HttpStatus.NOT_FOUND);
		}

		admin = adminService.DeleteAdmin(admin);
		AdminDTO adminDTO = new AdminDTO(admin);
				
		return new ResponseEntity<AdminDTO>(adminDTO, HttpStatus.OK);
	} 
}
