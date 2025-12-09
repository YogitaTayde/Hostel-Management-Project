package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name="person")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer user_id;
	private String name;
	private LocalDate dob;
	private String currentAddress;
	private String permanentAddress;
	private String email;
	private String moNo;
	private String aadharNo;
	private String education;
	private String parentsName;
	private String parentsNo;
	
	@OneToOne(mappedBy = "user",cascade = CascadeType.ALL)
	private Booking booking;
	
	@OneToOne
	@JoinColumn(name="bedId")
	private Bed bed;

}
