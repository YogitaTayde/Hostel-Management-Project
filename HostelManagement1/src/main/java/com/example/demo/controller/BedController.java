package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.BedDTO;
import com.example.demo.DTO.VacantBedDto;
import com.example.demo.Service.BedService;
import com.example.demo.entity.Bed;

@RestController
public class BedController {
	@Autowired
	BedService bedService;

	@PostMapping("Bed/{rID}")
	ResponseEntity<String> addBed(@RequestBody BedDTO dto, @PathVariable int rID) {
		bedService.saveBed(dto, rID);
		return new ResponseEntity<>("Bed added successfully", HttpStatus.CREATED);
	}

	@GetMapping("Beds/{hostelId}/{sharing}")
	ResponseEntity<Object> getVacantBeds(@PathVariable int hostelId, @PathVariable Integer sharing) {
		List<VacantBedDto> beds = bedService.getVacantBeds(hostelId, sharing);
		return new ResponseEntity<>(beds, HttpStatus.OK);
	}
	@GetMapping("page/Bed")
	ResponseEntity<Object> getBedPageById(@RequestParam int pageNo,@RequestParam  int size, @RequestParam String sortBy){
Page<Bed> bedPage=bedService.findEmployeePage(pageNo, size, sortBy);
	return new ResponseEntity<>(bedPage, HttpStatus.OK);
	}

}
