package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.BookingService;
import com.example.demo.entity.Booking;

@RestController
public class BookingController {
	@Autowired
	BookingService bookingService;

	@PostMapping("Booking/{uId}/{bId}")
	ResponseEntity<String> addBooking(@RequestBody Booking b, @PathVariable Integer uId, @PathVariable Integer bId) {
		bookingService.addBooking(b, uId, bId);
		return new ResponseEntity<>("booking added", HttpStatus.CREATED);
	}
}
