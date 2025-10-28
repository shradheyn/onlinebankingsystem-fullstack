package com.training.coforge.banking.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class UserRegistrationDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String transactionPassword;
    private String phoneNumber;
    private LocalDate dob;
    private String address;
}
