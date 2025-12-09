package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.Service.OrganizationService;
import com.example.demo.entity.Organization;

@RestController
public class OrganizationController {

	@Autowired
	OrganizationService organizationService;

	@PostMapping("organization")
	ResponseEntity<String> addOrganization(@RequestBody Organization organization) {
		organizationService.addOrganization(organization);
		return new ResponseEntity<>("organization added", HttpStatus.CREATED);
	}
	@GetMapping("organization")
	ResponseEntity<Object> getAllOrganization(){
	List<Organization> organizations =	organizationService.getAllOrganization();
		return new ResponseEntity<>(organizations,  HttpStatus.OK);
	}
	@GetMapping("organization/{id}")
	ResponseEntity<Organization> getOrganization(@PathVariable  int id){
		
		return new ResponseEntity<Organization>(organizationService.getOrganization(id), HttpStatus.OK);
	}
	ResponseEntity<String> deleteOrganization(int id){
		organizationService.deleteOrganization(id);
		return new ResponseEntity<String>("organization deleted", HttpStatus.OK);
	}
	@DeleteMapping("organization")
	ResponseEntity<String> deleteOrganizations(){
		return new ResponseEntity<String>("organizationa  deleted", HttpStatus.OK);
	}
}
