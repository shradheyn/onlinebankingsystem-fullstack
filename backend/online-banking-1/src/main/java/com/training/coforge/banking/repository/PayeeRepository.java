package com.training.coforge.banking.repository;

import com.training.coforge.banking.model.Payee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayeeRepository extends JpaRepository<Payee, Long> {
    List<Payee> findAllByUser_UserId(Long userId);
}
