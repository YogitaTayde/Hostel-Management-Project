package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.RoomDTO;
import com.example.demo.Repository.FloorRepo;
import com.example.demo.Repository.HostelRepo;
import com.example.demo.Repository.RoomRepo;
import com.example.demo.entity.Bed;
import com.example.demo.entity.Floor;
import com.example.demo.entity.Hostel;
import com.example.demo.entity.Room;

@Service
public class RoomServiceImpl implements RoomService {

	@Autowired
	RoomRepo roomRepo;

	@Autowired
	FloorRepo floorRepo;

	@Override
	public void saveRoom(Room dto, int fID) {
		// TODO Auto-generated method stub
		Floor floor = floorRepo.findById(fID).orElseThrow(() -> new RuntimeException("Floor not found"));
		int next = floor.getNoOfRooms() + 1;
		Room r = new Room();
		r.setRoomNo(dto.getRoomNo());

		r.setType(dto.getType());
		r.setNoOfBeds(0);

		floor.setNoOfRooms(next);
		r.setFloor(floor);
		Room r2 = roomRepo.save(r);
	}

	@Override
	public List<Room> getAllRooms() {
		// TODO Auto-generated method stub
		return roomRepo.findAll();
	}

	@Override
	public Room getRoomById(int id) {
		// TODO Auto-generated method stub
		return roomRepo.findById(id).get();
	}

}
