package com.example.demo.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Product;

@FeignClient(name = "PRODUCTSERVICE")
public interface ProductClient {
	
	@GetMapping("/product/getProductById/{id}")
	public Product getProductById(@PathVariable ("id") int id);

}
