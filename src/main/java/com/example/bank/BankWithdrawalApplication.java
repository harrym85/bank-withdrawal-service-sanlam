package com.example.bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BankWithdrawalApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankWithdrawalApplication.class, args);
	}
}