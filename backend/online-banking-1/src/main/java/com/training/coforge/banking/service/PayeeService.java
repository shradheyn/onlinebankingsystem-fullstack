package com.training.coforge.banking.service;

import com.training.coforge.banking.model.Payee;
import com.training.coforge.banking.model.User;
import com.training.coforge.banking.repository.PayeeRepository;
import com.training.coforge.banking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayeeService {

    private final PayeeRepository payeeRepository;
    private final UserRepository userRepository;

    // Add a payee (validate transaction password)
    public Payee addPayee(Long userId, Payee payeeRequest, String transactionPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Validate transaction password (Base64 encoded)
        String encodedInputPassword = Base64.getEncoder().encodeToString(transactionPassword.getBytes());
        if (!encodedInputPassword.equals(user.getTransactionPassword())) {
            throw new RuntimeException("Invalid Transaction Password");
        }

        payeeRequest.setUser(user);
        return payeeRepository.save(payeeRequest);
    }

    // List all payees for a user
    public List<Payee> listPayees(Long userId) {
        return payeeRepository.findAllByUser_UserId(userId);
    }

    // Delete a payee by ID
    public void deletePayee(Long payeeId) {
        Payee payee = payeeRepository.findById(payeeId)
                .orElseThrow(() -> new RuntimeException("Payee not found"));
        payeeRepository.delete(payee);
    }
}
