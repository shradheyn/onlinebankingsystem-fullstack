package com.training.coforge.banking.dto;

import lombok.Data;

@Data
public class PasswordResetDTO {
    private String email;
    private String newPassword;
}
