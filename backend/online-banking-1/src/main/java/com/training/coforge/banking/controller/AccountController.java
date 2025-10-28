package com.training.coforge.banking.controller;

import com.training.coforge.banking.dto.AccountRequestDTO;

import com.training.coforge.banking.model.Account;
import com.training.coforge.banking.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/open")
    public ResponseEntity<Account> openAccount(@RequestBody AccountRequestDTO request) {
        Account newAccount = accountService.openAccount(request.getUserId(), request.getAccountType(), request.getInitialBalance());
        return ResponseEntity.ok(newAccount);
    }

    // Get summary
    @GetMapping("/summary/{userId}")
    public ResponseEntity<List<Account>> getSummary(@PathVariable Long userId) {
        List<Account> accounts = accountService.getAccountsByUserId(userId);
        return ResponseEntity.ok(accounts);
    }

    // Get statements between dates
    @GetMapping("/statement")
    public ResponseEntity<List<Account>> getStatement(@RequestParam Long userId,
                                                      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
                                                      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<Account> statements = accountService.getAccountStatement(userId, startDate, endDate);
        return ResponseEntity.ok(statements);
    }
    
    @PostMapping("/deposit/{accountId}")
    public ResponseEntity<String> depositMoney(
            @PathVariable Long accountId,
            @RequestParam Double amount,
            @RequestParam String transactionPassword,
            @RequestParam(required = false) String remarks) {

        accountService.deposit(accountId, amount, transactionPassword, remarks);
        return ResponseEntity.ok("Deposit successful");
    }


}
