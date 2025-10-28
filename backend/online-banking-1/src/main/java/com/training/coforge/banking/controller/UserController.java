package com.training.coforge.banking.controller;

import com.training.coforge.banking.model.User;
import com.training.coforge.banking.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User registered = userService.registerUser(user);
        return ResponseEntity.ok(registered);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody com.training.coforge.banking.dto.LoginDTO loginDTO) {
        String email = loginDTO.getEmail();
        String password = loginDTO.getPassword();

        User user = userService.loginUser(email, password);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.badRequest().body("Invalid credentials!");
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String email) {
        String otp = userService.forgotPassword(email);
        if (otp != null) {
            return ResponseEntity.ok("OTP sent (for testing): " + otp);
        }
        return ResponseEntity.badRequest().body("Email not found!");
    }

    @PostMapping("/set-new-password")
    public ResponseEntity<String> setNewPassword(@RequestParam String email, @RequestParam String newPassword) {
        boolean success = userService.setNewPassword(email, newPassword);
        if (success) {
            return ResponseEntity.ok("Password updated successfully!");
        }
        return ResponseEntity.badRequest().body("Failed to update password!");
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<?> getProfile(@PathVariable Long userId) {
        Optional<User> user = userService.getUserProfile(userId);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.badRequest().body("User not found");
        }
    }

    
    @PutMapping("/profile/{userId}")
    public ResponseEntity<?> updateProfile(@PathVariable Long userId, @RequestBody User updatedUser) {
        User user = userService.updateUserProfile(userId, updatedUser);
        if (user != null)
            return ResponseEntity.ok(user);
        return ResponseEntity.badRequest().body("User not found");
    }
}
