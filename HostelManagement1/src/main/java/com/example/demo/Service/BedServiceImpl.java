package com.example.demo.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.BedDTO;
import com.example.demo.DTO.VacantBedDto;
import com.example.demo.Repository.BedRepo;
import com.example.demo.Repository.RoomRepo;
import com.example.demo.entity.Bed;
import com.example.demo.entity.Building;
import com.example.demo.entity.Floor;
import com.example.demo.entity.Hostel;
import com.example.demo.entity.Room;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;



@Service
public class BedServiceImpl implements BedService {
	@Autowired
	RoomRepo roomRepo;

	@Autowired
	BedRepo bedRepo;

	@Override
	public void saveBed(BedDTO dto, int rID) {
		// TODO Auto-generated method stub
		Room r = roomRepo.findById(rID).orElseThrow(() -> new RuntimeException("room not found"));

		int next = r.getNoOfBeds() + 1;
		Bed b = new Bed();

		b.setBed_no(dto.getBed_no());
		b.setPrice(dto.getPrice());
		b.setSharing(dto.getSharing());
		r.setNoOfBeds(next);
		b.setRoom(r);
		Bed b2 = bedRepo.save(b);
	}

	@Override
	public void getBed(int id) {
		// TODO Auto-generated method stub

	}
	
	public org.springframework.data.domain.Page<Bed> findEmployeePage(int pageNo,int size, String sortBy) {
		PageRequest pageable=PageRequest.of(pageNo, size, Sort.by(sortBy).descending());
		return bedRepo.findAll(pageable);
		
	}

	@Override
	public List<VacantBedDto> getVacantBeds(int hostelId, Integer sharing) {
		List<Bed> beds = bedRepo.findBySharingAndHostelId(hostelId, sharing);

		return beds.stream().map(bed -> {
			Room room = bed.getRoom();

			Floor floor = room.getFloor();
			Building building = floor.getBuilding();
			Hostel hostel = building.getHostel();

			VacantBedDto dto = new VacantBedDto();
			dto.setRNo(room.getRoomNo());
			dto.setFNo(floor.getFloor_no());
			dto.setBuidingName(building.getName());
			dto.setHostelName(hostel.getName());
			dto.setBNo(bed.getBed_no());
			dto.setPrice(bed.getPrice());

			return dto;
		}).collect(Collectors.toList());

	}
}
