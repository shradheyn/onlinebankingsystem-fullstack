package com.training.coforge.banking.service;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.training.coforge.banking.dto.FundTransferRequestDTO;
import com.training.coforge.banking.dto.FundTransferResponseDTO;
import com.training.coforge.banking.model.Account;
import com.training.coforge.banking.model.FundTransfer;
import com.training.coforge.banking.model.Transaction;
import com.training.coforge.banking.repository.AccountRepository;
import com.training.coforge.banking.repository.FundTransferRepository;
import com.training.coforge.banking.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FundTransferService {

    private final AccountRepository accountRepository;
    private final FundTransferRepository fundTransferRepository;
    private final TransactionRepository transactionRepository; // injected

    public FundTransferResponseDTO transferFunds(FundTransferRequestDTO request) {
        Account fromAccount = accountRepository.findById(request.getFromAccountId())
                .orElseThrow(() -> new RuntimeException("Sender account not found"));
        Account toAccount = accountRepository.findById(request.getToAccountId())
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        FundTransfer transfer = new FundTransfer();
        transfer.setFromAccount(fromAccount);
        transfer.setToAccount(toAccount);
        transfer.setAmount(request.getAmount());
        transfer.setTransferMode(request.getTransferMode().toUpperCase());
        transfer.setTransferDate(LocalDateTime.now());

        // Validate transaction password for NEFT
        if ("NEFT".equalsIgnoreCase(request.getTransferMode())) {
            String encodedInputPassword = Base64.getEncoder()
                    .encodeToString(request.getTransactionPassword().getBytes());
            String storedPassword = fromAccount.getUser().getTransactionPassword();

            if (!encodedInputPassword.equals(storedPassword)) {
                transfer.setStatus("FAILED");
                transfer.setRemarks("Invalid Transaction Password");
                fundTransferRepository.save(transfer);
                return mapToResponseDTO(transfer);
            }
        }

        // Check balance
        if (fromAccount.getBalance() < request.getAmount()) {
            transfer.setStatus("FAILED");
            transfer.setRemarks("Insufficient Balance");
            fundTransferRepository.save(transfer);
            return mapToResponseDTO(transfer);
        }

        // Update balances
        fromAccount.setBalance(fromAccount.getBalance() - request.getAmount());
        toAccount.setBalance(toAccount.getBalance() + request.getAmount());
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        // Mark success
        transfer.setStatus("SUCCESS");
        transfer.setRemarks("Transaction successful via " + request.getTransferMode());
        fundTransferRepository.save(transfer);

        // --- AUTOMATED TRANSACTIONS ---
        Transaction debitTransaction = new Transaction();
        debitTransaction.setAccount(fromAccount);
        debitTransaction.setAmount(request.getAmount());
        debitTransaction.setType("DEBIT");
        debitTransaction.setRemarks("Transferred to account " + toAccount.getAccountNumber());
        debitTransaction.setTransactionDate(LocalDateTime.now());

        Transaction creditTransaction = new Transaction();
        creditTransaction.setAccount(toAccount);
        creditTransaction.setAmount(request.getAmount());
        creditTransaction.setType("CREDIT");
        creditTransaction.setRemarks("Received from account " + fromAccount.getAccountNumber());
        creditTransaction.setTransactionDate(LocalDateTime.now());

        transactionRepository.save(debitTransaction);
        transactionRepository.save(creditTransaction);

        return mapToResponseDTO(transfer);
    }

    public List<FundTransferResponseDTO> getTransferHistory(Long userId) {
        List<FundTransfer> transfers = fundTransferRepository
                .findAllByFromAccount_User_UserIdOrToAccount_User_UserId(userId, userId);

        return transfers.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private FundTransferResponseDTO mapToResponseDTO(FundTransfer transfer) {
        FundTransferResponseDTO dto = new FundTransferResponseDTO();
        dto.setTransferId(transfer.getTransferId());
        dto.setFromAccountId(transfer.getFromAccount().getAccountId());
        dto.setToAccountId(transfer.getToAccount().getAccountId());
        dto.setAmount(transfer.getAmount());
        dto.setTransferMode(transfer.getTransferMode());
        dto.setStatus(transfer.getStatus());
        dto.setRemarks(transfer.getRemarks());
        dto.setTransferDate(transfer.getTransferDate());
        return dto;
    }
}
