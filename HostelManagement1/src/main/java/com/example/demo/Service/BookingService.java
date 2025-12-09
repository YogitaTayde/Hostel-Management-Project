package com.example.demo.Service;

import com.example.demo.entity.Booking;

public interface BookingService {
	void addBooking(Booking b, Integer uId, Integer bId);

	void getAllBooking();

}
