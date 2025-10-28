package com.training.coforge.banking.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepositRequest {
	private Long accountId;
	private Double amount;
	private String remarks;
}


