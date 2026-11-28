package com.example.demo.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
	
	@KafkaListener(topics = "order-topic-placeOrder" , groupId = "order-event-group")
	public void placeOrderEvent(String message) {
		System.out.println("Message Consumed : " + message);
	}

}
