package com.example.bank;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class WithdrawalService {

    private final AccountRepository accountRepository;
    private final OutboxRepository outboxRepository;
    private final ObjectMapper objectMapper;

    public WithdrawalService(AccountRepository accountRepository,
                             OutboxRepository outboxRepository,
                             ObjectMapper objectMapper) {
        this.accountRepository = accountRepository;
        this.outboxRepository = outboxRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public WithdrawalResult withdraw(Long accountId, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            saveEvent(accountId, amount, WithdrawalStatus.FAILED, "INVALID_AMOUNT");
            return WithdrawalResult.INVALID_AMOUNT;
        }

        if (!accountRepository.exists(accountId)) {
            saveEvent(accountId, amount, WithdrawalStatus.FAILED, "ACCOUNT_NOT_FOUND");
            return WithdrawalResult.ACCOUNT_NOT_FOUND;
        }

        int rowsUpdated = accountRepository.withdrawIfSufficientBalance(accountId, amount);

        if (rowsUpdated == 0) {
            saveEvent(accountId, amount, WithdrawalStatus.FAILED, "INSUFFICIENT_FUNDS");
            return WithdrawalResult.INSUFFICIENT_FUNDS;
        }

        saveEvent(accountId, amount, WithdrawalStatus.SUCCESSFUL, "SUCCESS");
        return WithdrawalResult.SUCCESS;
    }

    private void saveEvent(Long accountId,
                           BigDecimal amount,
                           WithdrawalStatus status,
                           String reason) {
        try {
            WithdrawalEvent event = new WithdrawalEvent(accountId, amount, status, reason);
            String payload = objectMapper.writeValueAsString(event);
            outboxRepository.save("WithdrawalEvent", payload);
        } catch (Exception e) {
            throw new RuntimeException("Failed to store withdrawal event in outbox", e);
        }
    }
}