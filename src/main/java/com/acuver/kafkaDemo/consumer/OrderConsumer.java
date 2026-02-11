package com.acuver.kafkaDemo.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

	@KafkaListener(topics = "order.created", groupId = "order-servcie")
	public void Consume(String msg)
	{
		System.out.println("Order created message is at consumer:"+msg);
	}
	
}
