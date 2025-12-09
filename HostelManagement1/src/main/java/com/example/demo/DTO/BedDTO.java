package com.example.demo.DTO;

import com.example.demo.entity.Room;

import lombok.Data;

@Data
public class BedDTO {
	private Integer id;
	private int bed_no;

	private Integer sharing;
	private int price;

}
