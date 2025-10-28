package com.training.coforge.banking.controller;

import com.training.coforge.banking.dto.FundTransferRequestDTO;
import com.training.coforge.banking.dto.FundTransferResponseDTO;
import com.training.coforge.banking.service.FundTransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fund-transfer")
@RequiredArgsConstructor
public class FundTransferController {

    private final FundTransferService fundTransferService;

    // POST: Transfer funds (NEFT/UPI)
    @PostMapping("/transfer")
    public ResponseEntity<FundTransferResponseDTO> transferFunds(@RequestBody FundTransferRequestDTO request) {
        FundTransferResponseDTO transferDTO = fundTransferService.transferFunds(request);
        return ResponseEntity.ok(transferDTO);
    }

    // GET: Fetch transfer history for a user
    @GetMapping("/history/{userId}")
    public ResponseEntity<List<FundTransferResponseDTO>> getTransferHistory(@PathVariable Long userId) {
        List<FundTransferResponseDTO> historyDTOs = fundTransferService.getTransferHistory(userId);
        return ResponseEntity.ok(historyDTOs);
    }
}
