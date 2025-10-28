package com.training.coforge.banking.service;

import com.training.coforge.banking.model.User;
import com.training.coforge.banking.repository.UserRepository;
import com.training.coforge.banking.utils.PasswordEncoderUtil;
import com.training.coforge.banking.utils.UpiIdGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final EmailService emailService; // Will be implemented later

    public User registerUser(User user) {
        // Encode both passwords
        user.setPassword(PasswordEncoderUtil.encode(user.getPassword()));
        user.setTransactionPassword(PasswordEncoderUtil.encode(user.getTransactionPassword()));

        // Generate UPI ID
        user.setUpiId(UpiIdGenerator.generateUpiId(user.getFirstName(), user.getLastName()));

        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isPresent()) {
            User user = existing.get();
            if (PasswordEncoderUtil.matches(password, user.getPassword())) {
                return user;
            }
        }
        return null;
    }

    public String forgotPassword(String email) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) return null;

        String otp = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        emailService.sendOtpEmail(email, otp);
        return otp;
    }

    public boolean setNewPassword(String email, String newPassword) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) return false;

        User user = userOpt.get();
        user.setPassword(PasswordEncoderUtil.encode(newPassword));
        userRepository.save(user);
        return true;
    }

    public Optional<User> getUserProfile(Long userId) {
        return userRepository.findById(userId);
    }

    public User updateUserProfile(Long userId, User updatedUser) {
        Optional<User> opt = userRepository.findById(userId);
        if (opt.isEmpty()) return null;

        User existing = opt.get();
        existing.setFirstName(updatedUser.getFirstName());
        existing.setLastName(updatedUser.getLastName());
        existing.setPhoneNumber(updatedUser.getPhoneNumber());
        existing.setAddress(updatedUser.getAddress());
        existing.setDob(updatedUser.getDob());

        return userRepository.save(existing);
    }
}
