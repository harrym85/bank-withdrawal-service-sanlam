package com.example.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaWithdrawalEventPublisher {

    private final KafkaTemplate<String, WithdrawalEvent> kafkaTemplate;
    private final String topic;

    public KafkaWithdrawalEventPublisher(
            KafkaTemplate<String, WithdrawalEvent> kafkaTemplate,
            @Value("${app.kafka.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publish(WithdrawalEvent event) {
        kafkaTemplate.send(topic, event.getAccountId().toString(), event);
    }
}