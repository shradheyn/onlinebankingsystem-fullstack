package com.training.coforge.banking.controller;

import com.training.coforge.banking.model.Admin;
import com.training.coforge.banking.model.Account;
import com.training.coforge.banking.service.AdminService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // Register new admin
    @PostMapping("/register")
    public ResponseEntity<Admin> registerAdmin(@RequestBody Admin admin) {
        return ResponseEntity.ok(adminService.registerAdmin(admin));
    }
    // Login as admin
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String username,
                                        @RequestParam String password) {
        Admin admin = adminService.login(username, password);

        if (admin != null) {
            return ResponseEntity.ok("Admin login successful");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body("Invalid username or password");
        }
    }


    // Get pending account requests
    @GetMapping("/requests")
    public ResponseEntity<List<Account>> getPendingRequests() {
        return ResponseEntity.ok(adminService.getPendingRequests());
    }

    // Approve account
    @PostMapping("/approve/{accountId}")
    public ResponseEntity<Account> approveAccount(@PathVariable Long accountId) {
        return ResponseEntity.ok(adminService.approveAccount(accountId));
    }

    // Reject account
    @PostMapping("/reject/{accountId}")
    public ResponseEntity<Account> rejectAccount(@PathVariable Long accountId) {
        return ResponseEntity.ok(adminService.rejectAccount(accountId));
    }
}
