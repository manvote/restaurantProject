package com.example.RestaurantProject.authpackage.service;

import com.example.RestaurantProject.authpackage.model.Staff;
import com.example.RestaurantProject.authpackage.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private StaffRepository userRepository;

    // simple login check (no JWT, no encryption)
    public boolean validateUser(String username, String password) {
        return userRepository.findByUsername(username)
                .map(user -> user.getPassword().equals(password)) // compare passwords
                .orElse(false);
    }

    public boolean updatePassword(String username, String newPassword) {
        Optional<Staff> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            Staff existingUser = user.get();
            existingUser.setPassword(newPassword); // in real case, hash the password
            userRepository.save(existingUser);
            return true;
        }
        return false;
    }

    public boolean registerUser(String username, String password) {
        // Check if username already exists
        if (userRepository.findByUsername(username).isPresent()) {
            return false; // user already exists
        }

        // Create new user
        Staff newUser = new Staff();
        newUser.setUsername(username);
        newUser.setPassword(password); // ideally hash the password

        userRepository.save(newUser);

        return true;
    }
}


