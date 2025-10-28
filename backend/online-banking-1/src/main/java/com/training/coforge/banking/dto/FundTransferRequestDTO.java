package com.training.coforge.banking.dto;

import lombok.Data;

@Data
public class FundTransferRequestDTO {
    private Long fromAccountId;
    private Long toAccountId;
    private Double amount;
    private String transactionPassword; // required only for NEFT
    private String transferMode; // NEFT or UPI
    private String remarks;
}
