package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.BuildingDTO;
import com.example.demo.Service.BuildingService;
import com.example.demo.entity.Building;

@RestController
public class BuildingController {
	@Autowired
	BuildingService buildingService;

	@PostMapping("Building/{hID}")
	ResponseEntity addBuilding(@RequestBody BuildingDTO Dto, @PathVariable Integer hID) {
		buildingService.saveBuilding(Dto, hID);
		return new ResponseEntity<>("Building added Successfully", HttpStatus.CREATED);
	}

	@GetMapping("Building/{id}")
	ResponseEntity<Building> getBuildingById(@PathVariable int id) {
		Building building = buildingService.getBuildingById(id);
		return new ResponseEntity<>(building, HttpStatus.OK);
	}

	@GetMapping("Buildings")
	ResponseEntity getAllBuildings() {
		List<Building> buildings = buildingService.getAllBuildings();
		return new ResponseEntity(buildings, HttpStatus.OK);
	}

}
