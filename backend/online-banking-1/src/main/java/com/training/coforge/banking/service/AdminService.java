package com.training.coforge.banking.service;

import com.training.coforge.banking.model.Admin;
import com.training.coforge.banking.model.Account;
import com.training.coforge.banking.repository.AdminRepository;
import com.training.coforge.banking.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepository;
    private final AccountRepository accountRepository;

    // Register a new admin
    public Admin registerAdmin(Admin admin) {
        admin.setRole("ADMIN");
        return adminRepository.save(admin);
    }

    // Login
    public Admin login(String username, String password) {
        return adminRepository.findByUsername(username)
                .filter(admin -> admin.getPassword().equals(password))
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }

    // Get pending account requests
    public List<Account> getPendingRequests() {
        return accountRepository.findByStatus("PENDING");
    }

    // Approve account request
    public Account approveAccount(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setStatus("APPROVED");
        return accountRepository.save(account);
    }

    // Reject account request
    public Account rejectAccount(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setStatus("REJECTED");
        return accountRepository.save(account);
    }
}
