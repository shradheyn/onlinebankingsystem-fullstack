package com.training.coforge.banking.service;


import com.training.coforge.banking.model.Account;
import com.training.coforge.banking.model.Transaction;
import com.training.coforge.banking.model.User;
import com.training.coforge.banking.repository.AccountRepository;
import com.training.coforge.banking.repository.TransactionRepository;
import com.training.coforge.banking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final TransactionRepository transactionRepository;

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

   

    /**
     * Open a new account for an existing user
     */
    public Account openAccount(Long userId, String accountType, Double initialBalance) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Account account = new Account();
        account.setUser(user);
        account.setAccountType(accountType);
        account.setBalance(initialBalance);
        account.setAccountNumber(generateAccountNumber(userId));
        account.setCreatedAt(LocalDateTime.now());
        account.setUpdatedAt(LocalDateTime.now());

        return accountRepository.save(account);
    }

    /**
     * Get all accounts belonging to a user
     */
    public List<Account> getAccountsByUserId(Long userId) {
        return accountRepository.findByUserUserId(userId);
    }

    /**
     * Get account statements filtered by creation date range
     */
    public List<Account> getAccountStatement(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        return accountRepository.findByUserUserId(userId).stream()
                .filter(acc -> !acc.getCreatedAt().isBefore(startDate) && !acc.getCreatedAt().isAfter(endDate))
                .toList();
    }

    /**
     * Generate a unique account number for a user
     */
    private String generateAccountNumber(Long userId) {
        long timestampSuffix = System.currentTimeMillis() % 10000;
        return "ACC" + (1000 + userId) + timestampSuffix;
    }
    
    public void deposit(Long accountId, Double amount, String transactionPassword, String remarks) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Encode the input password
        String encodedInputPassword = Base64.getEncoder()
                .encodeToString(transactionPassword.getBytes());

        // Compare with stored password
        String storedPassword = account.getUser().getTransactionPassword();
        if (!encodedInputPassword.equals(storedPassword)) {
            throw new RuntimeException("Invalid Transaction Password");
        }

        // Update balance
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        // Create CREDIT transaction
        Transaction creditTransaction = new Transaction();
        creditTransaction.setAccount(account);
        creditTransaction.setAmount(amount);
        creditTransaction.setType("CREDIT");
        creditTransaction.setRemarks(remarks != null ? remarks : "Deposit to account");
        creditTransaction.setTransactionDate(LocalDateTime.now());

        transactionRepository.save(creditTransaction);
    }

}
