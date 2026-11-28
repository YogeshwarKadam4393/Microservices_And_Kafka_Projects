package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/payment")
@Slf4j
public class PaymentController {
	
	
	@PostMapping("/add")
	public String addPayment() {
		
		return "Payment Added";
	}
	
	@GetMapping("/getPaymentDetails")
	public String getPaymentDetails() {
		
		log.info("GetPaymentDetails Process Started");
		
		return "Payment Id : 1001\n"
			+  "Payment Type : UPI\n"
			+  "Transaction Number : 873388738873\n";	

	}

}
