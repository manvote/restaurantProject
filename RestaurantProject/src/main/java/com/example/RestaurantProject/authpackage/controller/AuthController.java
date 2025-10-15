package com.example.RestaurantProject.authpackage.controller;

import com.example.RestaurantProject.authpackage.model.ForgotPasswordRequest;
import com.example.RestaurantProject.authpackage.model.LoginRequest;
import com.example.RestaurantProject.authpackage.model.SignupRequest;
import com.example.RestaurantProject.authpackage.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    @Autowired
    private AuthService userService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        boolean valid = userService.validateUser(request.getUsername(), request.getPassword());
        if (valid) {
            return ResponseEntity.ok("Login successful! Welcome " + request.getUsername());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password!");
        }
    }
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        boolean updated = userService.updatePassword(request.getUsername(), request.getNewPassword());
        if (updated) {
            return ResponseEntity.ok("Password updated successfully for user: " + request.getUsername());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found!");
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        boolean created = userService.registerUser(
                request.getUsername(),
                request.getPassword()

        );

        if (created) {
            return ResponseEntity.ok("User registered successfully: " + request.getUsername());
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists!");
        }
    }

}
