package com.training.coforge.banking.repository;

import com.training.coforge.banking.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccount_AccountIdOrderByTransactionDateDesc(Long accountId);

}
