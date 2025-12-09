package com.example.demo.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Payment {
	
	
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    private int amount;
	    private String currency;
	    private String status;
	    private String method;

	    private String razorpayOrderId;
	    private String razorpayPaymentId;
	    private String razorpaySignature;

	    @ManyToOne
	    @JoinColumn(name = "bed_id")
	    private Bed bed;

	    // getters, setters
	}
