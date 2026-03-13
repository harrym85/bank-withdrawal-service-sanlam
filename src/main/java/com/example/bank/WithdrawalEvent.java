package com.example.bank;

import java.math.BigDecimal;

public class WithdrawalEvent {

    private Long accountId;
    private BigDecimal amount;
    private WithdrawalStatus status;
    private String reason;

    public WithdrawalEvent() {
    }

    public WithdrawalEvent(Long accountId, BigDecimal amount, WithdrawalStatus status, String reason) {
        this.accountId = accountId;
        this.amount = amount;
        this.status = status;
        this.reason = reason;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public WithdrawalStatus getStatus() {
        return status;
    }

    public void setStatus(WithdrawalStatus status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}