package com.example.kafkacasestudy.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.kafkacasestudy.entity.Order;

@Service
public class Consumer {

	@KafkaListener(topics="kafkaTraining_Topic", groupId = "kafkaTraining_group")
	public void listenToTopic(Order receiverOrder) {
		System.out.println("The order received is "+receiverOrder);
	}

}
