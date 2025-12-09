package com.example.demo.DTO;

import jakarta.persistence.*;

@Entity

public class OrderDto {
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    private String razorpayOrderId;
	    private int amount;
	    private String currency;
	    private String status;     // CREATED, PAID, FAILED
	    private String receipt;

	    public int getId() {
	        return id;
	    }

	    public String getRazorpayOrderId() {
	        return razorpayOrderId;
	    }

	    public void setRazorpayOrderId(String razorpayOrderId) {
	        this.razorpayOrderId = razorpayOrderId;
	    }

	    public int getAmount() {
	        return amount;
	    }

	    public void setAmount(int amount) {
	        this.amount = amount;
	    }

	    public String getCurrency() {
	        return currency;
	    }

	    public void setCurrency(String currency) {
	        this.currency = currency;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public String getReceipt() {
	        return receipt;
	    }

	    public void setReceipt(String receipt) {
	        this.receipt = receipt;
	    }
	}


