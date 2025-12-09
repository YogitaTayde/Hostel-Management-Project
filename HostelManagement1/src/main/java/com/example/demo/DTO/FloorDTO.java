package com.example.demo.DTO;

import java.util.List;

import com.example.demo.entity.Room;

import lombok.Data;

@Data
public class FloorDTO {
	private int id;

	private int floor_no;

	
	private int noOfRooms;
}
