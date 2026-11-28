package com.example.demo.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;

@Service
public class OrderProducer {

	@Autowired
	public KafkaTemplate<String, String> producer;
	
	String msg = "Order Placed";
	
	public void placeOrder(){
		
//		Order order = new Order(101, "IPhone 18 Pro Max", 4500000.00);
		
		producer.send("order-topic-placeOrder", msg);
		
	}
	
}
