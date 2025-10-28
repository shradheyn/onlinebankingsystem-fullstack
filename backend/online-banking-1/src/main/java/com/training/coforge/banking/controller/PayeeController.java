package com.training.coforge.banking.controller;

import com.training.coforge.banking.model.Payee;
import com.training.coforge.banking.service.PayeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payee")
@RequiredArgsConstructor
public class PayeeController {

    private final PayeeService payeeService;

    // Add a new payee
    @PostMapping("/add")
    public ResponseEntity<Payee> addPayee(
            @RequestParam Long userId,
            @RequestParam String transactionPassword,
            @RequestBody Payee payeeRequest) {
        Payee payee = payeeService.addPayee(userId, payeeRequest, transactionPassword);
        return ResponseEntity.ok(payee);
    }

    // List all payees for a user
    @GetMapping("/list/{userId}")
    public ResponseEntity<List<Payee>> listPayees(@PathVariable Long userId) {
        List<Payee> payees = payeeService.listPayees(userId);
        return ResponseEntity.ok(payees);
    }

    // Delete a payee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePayee(@PathVariable Long id) {
        payeeService.deletePayee(id);
        return ResponseEntity.ok("Payee deleted successfully");
    }
}
