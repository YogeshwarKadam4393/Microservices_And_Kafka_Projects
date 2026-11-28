package com.example.demo.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "PAYMENTSERVICE")
public interface PaymentClient {
	
	@PostMapping("/payment/add")
	public String addPayment();
	
	@GetMapping("/payment/getPaymentDetails")
	public String getPaymentDetailsFromPaymentService();

}
