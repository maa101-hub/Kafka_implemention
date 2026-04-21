package com.example.kafkademo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.kafkademo.service.KafkaProducer;

@RestController
@RequestMapping("/kafka")
public class KafkaController {
	@Autowired
	private KafkaProducer kafkaProducer;
	@GetMapping("/send/{message}")
	public String sendMessage() {
		// 这里可以调用KafkaProducer发送消息的逻辑
		kafkaProducer.send("test-topic", "Hello, Kafka!");
		return "Message sent to Kafka!";
	}

}
