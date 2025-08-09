package com.example.kafkacasestudy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.kafkacasestudy.entity.Order;

@Service
public class Producer {
	
	
	 @Autowired
	  private KafkaTemplate<String, Object> kafkaTemplate;
	 
	 public void sendOrder(Order order) {
	        kafkaTemplate.send("kafkaTraining_Topic", order);
	        
	    }

}
