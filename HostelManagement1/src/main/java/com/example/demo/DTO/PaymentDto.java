package com.example.demo.DTO;

import lombok.Data;

@Data
public class PaymentDto {
	
	
	    private String razorpayOrderId;
	    private String razorpayPaymentId;
	    private String razorpaySignature;
	    private String method;
	    private String status;
	    private int bedId;
	}



