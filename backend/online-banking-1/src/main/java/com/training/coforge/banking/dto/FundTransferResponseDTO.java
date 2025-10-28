package com.training.coforge.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FundTransferResponseDTO {
    private Long transferId;
    private Long fromAccountId;
    private Long toAccountId;
    private Double amount;
    private String transferMode;
    private String status;
    private String remarks;
    private LocalDateTime transferDate;
}
