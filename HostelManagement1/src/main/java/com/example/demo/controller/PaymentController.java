package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.DTO.OrderResponse;
import com.example.demo.DTO.PaymentDto;
import com.example.demo.Service.PaymentService;
import com.example.demo.entity.Payment;
import com.razorpay.RazorpayException;

@RestController

@RequestMapping("/api/payment")
public class PaymentController {
	
	    @Autowired
	    private PaymentService paymentService;

	    @PostMapping("/create-order")
	    public ResponseEntity<?> createOrder(
	            @RequestParam int amount,
	            @RequestParam int bedId) {

	        try {
	            OrderResponse response = paymentService.createOrder(amount, bedId);
	            return ResponseEntity.ok(response);

	        } catch (Exception e) {
	            return ResponseEntity.status(400)
	                    .body("Error: " + e.getMessage());
	        }
	    }

	    @PostMapping("/save")
	    public ResponseEntity<?> savePayment(@RequestBody PaymentDto dto) {
	        try {
	            paymentService.addPayment(dto);
	            return ResponseEntity.ok("Payment saved");
	        } catch (Exception e) {
	            return ResponseEntity.badRequest().body(e.getMessage());
	        }
	    }
	}

	   
	   
    