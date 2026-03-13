package com.example.bank;

public interface WithdrawalEventPublisher {
    void publish(WithdrawalEvent event);
}