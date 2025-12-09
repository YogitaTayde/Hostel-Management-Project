package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;   // ✔ correct import
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@Controller
public class RazerpayController {


	    @Value("${razorpay.key.id}")
	    private String razorpayKey;

	    @GetMapping("paymentPage")
	    public String openRazorpayPage(Model model) {
	        model.addAttribute("razorpayKey", razorpayKey);
	        return "payment";
	    }
	}
