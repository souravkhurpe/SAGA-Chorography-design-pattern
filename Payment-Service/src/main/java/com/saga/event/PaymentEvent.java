package com.saga.event;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class PaymentEvent {

	@Bean
	public NewTopic paymentEventTopic() {

		return TopicBuilder.name("payment-event").build();
	}
}
