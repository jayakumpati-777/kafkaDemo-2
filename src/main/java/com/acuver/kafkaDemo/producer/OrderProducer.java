package com.acuver.kafkaDemo.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

	private KafkaTemplate<String, String> kafkaTemplate;
	
	private static String topic = "order.created";
	
	public OrderProducer(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	
	public void sendMessage(String msg)
	{
		System.out.println("order created message is at producer:"+msg);
		
		kafkaTemplate.send(topic, msg);
		
		System.out.println("Order created message is at kafka:"+msg);
	}
	
	
}
