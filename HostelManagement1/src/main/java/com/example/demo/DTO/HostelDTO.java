package com.example.demo.DTO;

import java.awt.Image;
import java.util.List;

import com.example.demo.entity.Building;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class HostelDTO {

	private String name;
	private String address;
	private int capacity;
	private String contactNo;
	private String type;
	private String website;

	private int maxBuildings;
//	private List<Building> buildings;
}
