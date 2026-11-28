package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;

@Service
public class ProductServiceImpl implements ProductService{

	@Override
	public Product getProductById(int id) {

	    if (id != 1) {
	        throw new RuntimeException("Invalid Product Id");
	    }

	    Product product = new Product();

	    product.setProductId(1);
	    product.setProductName("iPhone 18 Pro Max");
	    product.setProductPrice(150000);

	    return product;
	}

}
