package com.example.bankguardai;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/atm")
public class ATMController {

    private double balance = 10000;
    private String correctPin = "1234";
    private int failedAttempts = 0;
    private boolean accountLocked = false;
    private List<String> transactions = new ArrayList<>();
    private int fraudScore = 0;

    @GetMapping("/balance")
    public String checkBalance() {
        return "Your balance is: " + balance;
    }

    @PostMapping("/withdraw/{amount}/{pin}")
    public String withdraw(@PathVariable double amount, @PathVariable String pin) {

        if (accountLocked) {
            return " Account is locked due to multiple wrong PIN attempts!";
        }

        if (!pin.equals(correctPin)) {
            failedAttempts++;

            if (failedAttempts >= 3) {
                accountLocked = true;
                return " Account locked! Too many wrong PIN attempts.";
            }

            return " Wrong PIN! Attempt: " + failedAttempts;
        }

        failedAttempts = 0;

        fraudScore = 0;

        if (amount > 5000) {
            fraudScore += 50;
        }

        if (amount > 8000) {
            fraudScore += 30;
        }

        if (failedAttempts > 0) {
            fraudScore += 20;
        }

        if (fraudScore >= 70) {
            transactions.add("Fraud Detected! Score: " + fraudScore);
            return " Transaction blocked due to suspected fraud! Fraud Score: " + fraudScore;
        }

        if (amount > balance) {
            return "Insufficient balance!";
        }

        if (amount > 5000) {
            return " AI Alert : Large withdrawal detected!";
        }

        balance -= amount;
        transactions.add("Withdraw: " + amount);
        return "Withdrawal successful. Remaining balance: " + balance;
    }

    @PostMapping("/deposit/{amount}")
    public String deposit(@PathVariable double amount) {
        balance += amount;
        transactions.add("Deposit: " + amount);
        return "Deposit successful. New balance: " + balance;
    }

    @GetMapping("/transactions")
    public List<String> getTransactions() {
        return transactions;
    }
}