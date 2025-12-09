package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.BedRepo;
import com.example.demo.Repository.BookingRepo;
import com.example.demo.Repository.RoomRepo;
import com.example.demo.Repository.UserRepo;
import com.example.demo.entity.Bed;
import com.example.demo.entity.Booking;
import com.example.demo.entity.Room;
import com.example.demo.entity.User;

@Service
public class BookingServiceImpl implements BookingService {
	@Autowired
	BookingRepo bookingRepo;

	@Autowired
	UserRepo userRepo;

	@Autowired
	BedRepo bedRepo;

	@Override
	public void addBooking(Booking b, Integer uId, Integer bId) {
		// TODO Auto-generated method stub
		User user = userRepo.findById(uId).get();
		Bed bed = bedRepo.findById(bId).get();
		Booking booking = new Booking();
		booking.setUser(user);
		booking.setBed(bed);
		bookingRepo.save(b);
	}

	@Override
	public void getAllBooking() {
		// TODO Auto-generated method stub

	}

}
