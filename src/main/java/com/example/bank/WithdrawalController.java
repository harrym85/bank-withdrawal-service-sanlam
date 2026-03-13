package com.example.bank;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/bank")
public class WithdrawalController {

    private final WithdrawalService withdrawalService;

    public WithdrawalController(WithdrawalService withdrawalService) {
        this.withdrawalService = withdrawalService;
    }

    @GetMapping("/")
    public String home() {
        return "Bank Withdrawal Service Running";
    }

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(@RequestParam Long accountId,
                                           @RequestParam BigDecimal amount) {

        WithdrawalResult result = withdrawalService.withdraw(accountId, amount);

        return switch (result) {
            case SUCCESS -> ResponseEntity.ok("Withdrawal successful");
            case INSUFFICIENT_FUNDS -> ResponseEntity.badRequest().body("Insufficient funds for withdrawal");
            case ACCOUNT_NOT_FOUND -> ResponseEntity.badRequest().body("Account not found");
            case INVALID_AMOUNT -> ResponseEntity.badRequest().body("Invalid withdrawal amount");
            case FAILURE -> ResponseEntity.internalServerError().body("Withdrawal failed");
        };
    }
}