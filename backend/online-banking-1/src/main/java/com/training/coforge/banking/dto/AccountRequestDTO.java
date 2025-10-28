package com.training.coforge.banking.dto;

import lombok.Data;

@Data
public class AccountRequestDTO {
	private Long userId;
	private String accountType;
	private Double initialBalance;
}


