package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.config.OrderClient;
import com.example.demo.config.PaymentClient;
import com.example.demo.config.ProductClient;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {

	@Autowired
	public ProductClient productClient;

	@Autowired
	public OrderClient orderClient;

	@Autowired
	public PaymentClient paymentClient;
	
	
	@PostMapping("/add")
	public String addUser() {
		
		return "User Added";
	}

	@GetMapping("/login")
	public String login() {

		log.info("User login request received");
		
		log.info("Get All Products Details Request Received");
		
		String product = productClient.getAllProductsFromProdoctService();
		
		log.info("Get Order Details Request Received");

		String order = orderClient.getOrderDetailsFromOrderService();
		
		log.info("Get Payment Details Request Received");
		
		String payment = paymentClient.getPaymentDetailsFromPaymentService();
		
		String userDetails = "Product Details : " + product +"\n"+ 
		                     "Order Details   : " + order +"\n"+ 
				             "Payment Details : " + payment ; 
		
		log.info("User Login Method Closed");

		return userDetails;
	}
}