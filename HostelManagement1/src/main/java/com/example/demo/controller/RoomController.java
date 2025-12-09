package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.RoomDTO;
import com.example.demo.Service.RoomService;
import com.example.demo.entity.Room;

@RestController
public class RoomController {
	@Autowired
	RoomService roomService;

	@PostMapping("room/{fID}")
	ResponseEntity addRoom(@RequestBody Room Dto, @PathVariable int fID) {
		roomService.saveRoom(Dto, fID);
		return new ResponseEntity<>("room added", HttpStatus.CREATED);
	}
}
