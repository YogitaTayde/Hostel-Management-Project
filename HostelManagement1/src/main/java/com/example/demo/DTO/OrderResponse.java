package com.example.demo.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class OrderResponse {
	
	    private String orderId;
	    private int amount;
	    private String currency;
	    private String key;
	}
