package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/product")
@Slf4j
public class ProductController {

	@Autowired
	public Environment env;

	@Autowired
	public ProductService productService;

	@PostMapping("/add")
	public String addProduct() {

		String port = env.getProperty("server.port");

		return "Product Added " + port;
	}

	@GetMapping("/getAllProducts")
	public String getAllProducts() {

		log.info("Fetching all products");

		return " IPhone 18 Pro Max, IPhone 18 Pro, IPhone 18";
	}

	@GetMapping("/getProductById/{id}")
	public Product getProductById(@PathVariable("id") int id) {

		return productService.getProductById(id);

	}

}