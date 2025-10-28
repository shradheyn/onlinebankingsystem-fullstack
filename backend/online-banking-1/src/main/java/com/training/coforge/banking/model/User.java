package com.training.coforge.banking.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;  // Base64 encoded

    @Column(nullable = false)
    private String transactionPassword; // Base64 encoded

    @Column(unique = true)
    private String upiId;

    private String phoneNumber;
    private LocalDate dob;
    private String address;
}
