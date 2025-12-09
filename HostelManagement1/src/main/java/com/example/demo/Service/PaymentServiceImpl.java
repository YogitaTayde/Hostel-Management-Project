package com.example.demo.Service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.OrderResponse;
import com.example.demo.DTO.PaymentDto;
import com.example.demo.Repository.BedRepo;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.entity.Bed;
import com.example.demo.entity.Payment;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;


@Service
public class PaymentServiceImpl implements PaymentService{
	
	
	  @Value("${razorpay.key.id}") 
	  private String razorpayKey;
	  
	  @Value("${razorpay.key.secret}")
	  private String razorpaySecret;
	  
	  @Autowired
	  private PaymentRepository paymentRepository;
	  
	  @Autowired 
	  private BedRepo bedRepository;
	  
	  @Override
	  public OrderResponse createOrder(int amount, int bedId) throws
	  RazorpayException {
	  
	  RazorpayClient client = new RazorpayClient(razorpayKey, razorpaySecret);
	  
	  JSONObject options = new JSONObject();
	  options.put("amount", amount * 100);
	  // in paise 
	  options.put("currency", "INR"); 
	  options.put("receipt", "order_" +
	  System.currentTimeMillis());
	  
	  Order order = client.orders.create(options);
	  
	  String razorpayOrderId = order.get("id");
	  
	  // ---- Save Order in DB ----
	  Payment payment = new Payment();
	  payment.setAmount(amount); 
	  payment.setCurrency("INR");
	  payment.setStatus("ORDER_CREATED");
	  payment.setRazorpayOrderId(razorpayOrderId);
	  
	  Bed bed = bedRepository.findById(bedId) .orElseThrow(() -> new
	  RuntimeException("Bed not found"));
	  
	  payment.setBed(bed);
	  
	  paymentRepository.save(payment);
	  
	  return new OrderResponse( razorpayOrderId, amount, "INR", razorpayKey ); }
	  
	  @Override 
	  public void addPayment(PaymentDto dto) {
	  
	  Payment payment =
	  paymentRepository.findByRazorpayOrderId(dto.getRazorpayOrderId());
	  
	  if (payment == null) throw new RuntimeException("Payment order not found");
	  
	  payment.setStatus(dto.getStatus()); payment.setMethod(dto.getMethod());
	  payment.setRazorpayPaymentId(dto.getRazorpayPaymentId());
	  payment.setRazorpaySignature(dto.getRazorpaySignature());
	  
	  paymentRepository.save(payment); 
	  }

	  @Override
	  public Payment getPayment(int id) {
		// TODO Auto-generated method stub
		return null;
	  }

	  @Override
	  public OrderResponse createOrder(int amount) throws RazorpayException {
		// TODO Auto-generated method stub
		return null;
	  }

	  @Override
	  public OrderResponse createOrder1(int bedId) throws RazorpayException {
		// TODO Auto-generated method stub
		return null;
	  }
}
	 
		