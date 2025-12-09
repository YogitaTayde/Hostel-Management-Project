package com.example.demo.Service;

import com.example.demo.DTO.OrderResponse;
import com.example.demo.DTO.PaymentDto;
import com.example.demo.entity.Payment;
import com.razorpay.RazorpayException;

public interface PaymentService {
 void addPayment(PaymentDto paymentDto);
 Payment getPayment(int id);
 OrderResponse createOrder(int amount) throws RazorpayException ;
 OrderResponse createOrder(int amount, int bedId) throws RazorpayException;
 OrderResponse createOrder1(int bedId) throws RazorpayException;
 
}
