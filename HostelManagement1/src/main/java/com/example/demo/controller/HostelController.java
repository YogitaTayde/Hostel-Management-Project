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

import com.example.demo.DTO.HostelDTO;
import com.example.demo.Service.HostelService;
import com.example.demo.entity.Hostel;

@RestController
public class HostelController {
	@Autowired
	HostelService hostelService;

	@PostMapping("/Hostel/{oId}")
	ResponseEntity<String> addHostel(@RequestBody HostelDTO dto, @PathVariable int oId) {
		hostelService.saveHostel(dto, oId);
		return new ResponseEntity<>("Hostel Added", HttpStatus.CREATED);
	}

	@GetMapping("/Hostel/{id}")
	ResponseEntity<Hostel> getHostelById(@PathVariable int id) {
		Hostel hostel = hostelService.getHostelById(id);
		return new ResponseEntity<>(hostel, HttpStatus.OK);
	}

	@GetMapping("/Hostels")
	ResponseEntity<List<Hostel>> getAllHostels() {
		List<Hostel> hostels = hostelService.getAllHostels();
		return new ResponseEntity(hostels, HttpStatus.OK);
	}

	@DeleteMapping("/Hostels")
	ResponseEntity deleteAllHostels() {
		hostelService.deleteAllHostels();
		return new ResponseEntity<>("all hostel deleted", HttpStatus.OK);
	}

	@DeleteMapping("/Hostel/{id}")
	ResponseEntity deleteHostelById(@PathVariable int id) {
		hostelService.deleteHostelById(id);
		return new ResponseEntity<>("hostel Deleted", HttpStatus.OK);
	}

}
