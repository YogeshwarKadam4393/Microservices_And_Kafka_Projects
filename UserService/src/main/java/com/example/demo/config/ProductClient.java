package com.example.demo.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "PRODUCTSERVICE")
public interface ProductClient {
	
	@PostMapping("/product/add")
	public String addProduct();
	
	@GetMapping("/product/getAllProducts")
	public String getAllProductsFromProdoctService();

}
