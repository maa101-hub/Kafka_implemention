package com.example.kafkademo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
	@Autowired 
	private KafkaTemplate<String, String> kafkaTemplate;
	public void send(String topic, String message) {
		kafkaTemplate.send("test-topic", message);
		System.out.println("Message sent to Kafka: " + message);
	}

}
