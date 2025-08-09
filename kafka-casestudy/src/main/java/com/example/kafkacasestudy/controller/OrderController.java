package com.example.kafkacasestudy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.kafkacasestudy.entity.Order;
import com.example.kafkacasestudy.service.Producer;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
	 @Autowired
	 private Producer producer;

	 @PostMapping
	  public String placeOrder(@RequestBody Order order) {
	        producer.sendOrder(order);
	        return "Order sent successfully: " + order.getOrderId();
	    }

}
