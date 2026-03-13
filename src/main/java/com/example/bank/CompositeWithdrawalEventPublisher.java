package com.example.bank;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CompositeWithdrawalEventPublisher implements WithdrawalEventPublisher {

    private final KafkaWithdrawalEventPublisher kafkaPublisher;
    private final SnsWithdrawalEventPublisher snsPublisher;

    public CompositeWithdrawalEventPublisher(KafkaWithdrawalEventPublisher kafkaPublisher,
                                             SnsWithdrawalEventPublisher snsPublisher) {
        this.kafkaPublisher = kafkaPublisher;
        this.snsPublisher = snsPublisher;
    }

    @Override
    public void publish(WithdrawalEvent event) {
        kafkaPublisher.publish(event);
        snsPublisher.publish(event);
    }
}