package com.training.coforge.banking.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendOtpEmail(String toEmail, String otp) {
        // Simulated email sending for development
        System.out.println("========================================");
        System.out.println("📧 Sending OTP Email...");
        System.out.println("To: " + toEmail);
        System.out.println("Subject: Password Reset OTP");
        System.out.println("Body: Your OTP for password reset is: " + otp);
        System.out.println("========================================");
    }

    public void sendRegistrationConfirmation(String toEmail, String name) {
        System.out.println("========================================");
        System.out.println("✅ Registration Successful!");
        System.out.println("To: " + toEmail);
        System.out.println("Hello " + name + ", your account has been created successfully.");
        System.out.println("========================================");
    }

    public void sendUpiCreatedNotification(String toEmail, String upiId) {
        System.out.println("========================================");
        System.out.println("💳 UPI ID Created Notification");
        System.out.println("To: " + toEmail);
        System.out.println("Your unique UPI ID is: " + upiId);
        System.out.println("========================================");
    }
}
