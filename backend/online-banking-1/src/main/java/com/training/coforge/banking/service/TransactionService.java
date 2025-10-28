package com.training.coforge.banking.service;

import com.training.coforge.banking.model.Account;
import com.training.coforge.banking.model.Transaction;
import com.training.coforge.banking.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    // Record a new transaction
    public Transaction addTransaction(Account account, String type, Double amount, String remarks, String reference) {
        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setRemarks(remarks);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setReference(reference);

        return transactionRepository.save(transaction);
    }

    // Get all transactions for an account
    public List<Transaction> getTransactionsForAccount(Long accountId) {
        return transactionRepository.findByAccount_AccountIdOrderByTransactionDateDesc(accountId);
    }
    
    
}
