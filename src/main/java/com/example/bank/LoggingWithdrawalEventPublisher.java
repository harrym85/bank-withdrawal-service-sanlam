package com.example.bank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingWithdrawalEventPublisher implements WithdrawalEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(LoggingWithdrawalEventPublisher.class);

    @Override
    public void publish(WithdrawalEvent event) {
        log.info("Published withdrawal event: accountId={}, amount={}, status={}",
                event.getAccountId(),
                event.getAmount(),
                event.getStatus());
    }
}