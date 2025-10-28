package com.training.coforge.banking.repository;

import com.training.coforge.banking.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findByUserUserId(Long userId);
    
    List<Account> findByStatus(String status);
}
