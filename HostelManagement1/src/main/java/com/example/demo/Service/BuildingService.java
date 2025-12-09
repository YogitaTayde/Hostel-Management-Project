package com.example.demo.Service;

import java.util.List;

import com.example.demo.DTO.BuildingDTO;
import com.example.demo.entity.Building;
import com.example.demo.entity.Hostel;

public interface BuildingService {
	void saveBuilding(BuildingDTO dto, int hID);

List<Building>  getAllBuildings();
Building getBuildingById(int id);
void deleteAllBuildings ();
void deleteBuldingById(int id);

}
