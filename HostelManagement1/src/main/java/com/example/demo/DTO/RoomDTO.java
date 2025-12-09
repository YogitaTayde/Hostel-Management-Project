package com.example.demo.DTO;

import java.util.List;

import com.example.demo.entity.Bed;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class RoomDTO {

	private int id;
	private int roomNo;
	private String type;

}
