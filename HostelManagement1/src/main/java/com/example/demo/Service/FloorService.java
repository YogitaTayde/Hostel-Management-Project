
  package com.example.demo.Service;
  
  import java.util.List;

import com.example.demo.DTO.FloorDTO;
import com.example.demo.entity.Floor;
  
  public interface FloorService {
	  void saveFloor(FloorDTO dto,int bID); 
	  Floor getFloor(int id); 
	  List< Floor> getFloors();
  
  }
 