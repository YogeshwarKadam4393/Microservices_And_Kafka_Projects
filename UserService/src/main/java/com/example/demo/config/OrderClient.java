package com.example.demo.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "ORDERSERVICE")
public interface OrderClient {
	
	@PostMapping("/order/add")
	public String addOrder();
	
	@GetMapping("/order/getOrderDetails")
	public String getOrderDetailsFromOrderService();
}
