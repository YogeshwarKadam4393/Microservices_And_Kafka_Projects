package com.example.demo.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Product {
	
	private int productId;
	
	private String productName;
	
	private  double productPrice;
		
}
