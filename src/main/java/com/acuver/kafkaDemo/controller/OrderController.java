package com.acuver.kafkaDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.acuver.kafkaDemo.producer.OrderProducer;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	
	private OrderProducer producer;
	
	@Autowired
	public OrderController(OrderProducer producer) {
		// TODO Auto-generated constructor stub
		this.producer=producer;
	}
	
	@PostMapping("/create")
	public String sendOrdercreate(@RequestBody String msg)
	{
		producer.sendMessage(msg);
		return "order-created-message is at controller:"+msg;
	}
}
