
package com.example.demo.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.DTO.FloorDTO;
import com.example.demo.Repository.BuildingRepo;
import com.example.demo.Repository.FloorRepo;
import com.example.demo.Repository.RoomRepo;
import com.example.demo.entity.Building;
import com.example.demo.entity.Floor;

@Service
public class FloorServiceImpl implements FloorService {

	@Autowired
	FloorRepo floorRepo;

	@Autowired
	BuildingRepo buildingRepo;

	@Autowired
	RoomRepo roomRepo;

	public void saveFloor(FloorDTO dto, int bID) {

		Building building = buildingRepo.findById(bID).orElseThrow(() -> new RuntimeException("Building not found"));
		Floor f = new Floor();
		
			int next = building.getNoOfFloors() + 1;
			f.setFloor_no(dto.getFloor_no());
			//f.setNoOfRooms(dto.getNoOfRooms());
			building.setNoOfFloors(next);
			f.setBuilding(building);
			f.setNoOfRooms(0);
			//building.setNoOfFloors(dto.get);
			
			Floor f2 = floorRepo.save(f);

		}
	
		/*
		 * @Override public Floor getFloor( Floor floor , int id) { // TODO
		 * Auto-generated method stub FloorDTO floorDTO=new FloorDTO();
		 * floorDTO.setFloor_no(floor.getFloor_no());
		 * floorDTO.setNoOfRooms(floor.getNoOfRooms()); floorDTO.setId(floor.getId());
		 * return floorRepo.findById(id).get(); }
		 */

	@Override
	public List<Floor> getFloors() {
		// TODO Auto-generated method stub
		return floorRepo.findAll();
	}

	@Override
	public Floor getFloor(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}