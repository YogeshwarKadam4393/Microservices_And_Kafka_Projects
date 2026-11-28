package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.kafka.OrderProducer;

@Service
public class OrderService {

	@Autowired
	public OrderProducer producer;

	public void placeOrder() {
		
		producer.placeOrder();
		
	}
	
}
