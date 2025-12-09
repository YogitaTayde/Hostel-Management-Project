package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DTO.BuildingDTO;
import com.example.demo.DTO.FloorDTO;
import com.example.demo.HostelManagement1Application;
import com.example.demo.Repository.BuildingRepo;
import com.example.demo.Repository.FloorRepo;
import com.example.demo.Repository.HostelRepo;
import com.example.demo.entity.Building;
import com.example.demo.entity.Floor;
import com.example.demo.entity.Hostel;

@Service
public class BuildingServiceImpl implements BuildingService {

	@Autowired
	BuildingRepo buildingRepo;

	@Autowired
	HostelRepo hostelRepo;

	@Autowired
	FloorRepo floorRepo;

	@Override
	public void saveBuilding(BuildingDTO Dto, int hID) {

		Hostel hostel = hostelRepo.findById(hID).orElseThrow(() -> new RuntimeException("Hostel not found"));

		int currentCount = hostel.getNo_Of_Buildings();
		if (currentCount >= hostel.getMaxbuildings()) {
			throw new RuntimeException("admin allowed only " + hostel.getMaxbuildings());
		} else {
			int next = currentCount + 1;

			Building b = new Building();
			b.setName(Dto.getName());
		//	b.setMaxFloors(Dto.getMaxFloors());
		//	b.setNoOfFloors(0);
			b.setWarden(Dto.getWarden());
			b.setHostel(hostel);

			hostel.setNo_Of_Buildings(next);

			Building b2 = buildingRepo.save(b);

		}
	}

	@Override
	public List<Building> getAllBuildings() {

		return buildingRepo.findAll();

	}

	@Override
	public Building getBuildingById(int id) {
		// TODO Auto-generated method stub

		return buildingRepo.findById(id).get();
	}

	@Override
	public void deleteAllBuildings() {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteBuldingById(int id) {
		// TODO Auto-generated method stub

	}
} /*
	 * for(int i=1;i<=lDto.ge) Building b=new Building(); b.setName(lDto.getName());
	 * b.setNoOfloors(lDto.getNoOfloors()); b.setWarden(lDto.getWarden());
	 * b.setHostel(hostel); Building b2= buildingRepo.save(b);
	 */
