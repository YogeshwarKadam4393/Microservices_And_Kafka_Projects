package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.config.ProductClient;
import com.example.demo.entity.Product;
import com.example.demo.service.OrderService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/order")
@Slf4j
public class OrderController {

	@Autowired
	public ProductClient productClient;
	
	@Autowired
	public OrderService orderService;

	@PostMapping("/add")
	public String addOrder() {

		return "Order Added";
	}

	@GetMapping("/getOrderDetails")
	public String getOrderDetails() {

		log.info("Fetching Order details");

		return "Order Id   : 101\n" + "Order By   : Yogeshwar Kadam\n" + "Quantity   : 1\n"
				+ "Order Name : IPhone 18 Pro Max";
	}

	@GetMapping("/getProductById")
	@CircuitBreaker(name = "ProductService", fallbackMethod = "getProductFallback")
	public ResponseEntity<Product> getProductById() {

		return new ResponseEntity<Product>(productClient.getProductById(1), HttpStatus.OK);
	}

	public ResponseEntity<?> getProductFallback(Exception ex) {

		return new ResponseEntity<String>("Product Service is UnAvailables",HttpStatus.SERVICE_UNAVAILABLE);
	}
	
	
	// Kafka Producer
	@GetMapping("/placeOrder")
	public String placeOrder() {
		
		orderService.placeOrder();
		
		return "Order Sent";
	}

}