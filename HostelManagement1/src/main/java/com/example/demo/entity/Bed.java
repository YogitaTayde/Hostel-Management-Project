package com.example.demo.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Bed {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private int bed_no;;
	private Integer sharing;
	private int price;

	@ManyToOne
	@JoinColumn(name = "room_id")
	private Room room;

	@OneToOne(mappedBy = "bed", cascade = CascadeType.ALL)

	private Booking booking;

	@OneToOne(mappedBy = "bed")
	private Payment payment;

	@OneToOne(mappedBy = "bed")
	private User user;
	
	

}
