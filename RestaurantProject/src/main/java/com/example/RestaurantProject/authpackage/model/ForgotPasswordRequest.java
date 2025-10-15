package com.example.RestaurantProject.authpackage.model;

public class ForgotPasswordRequest {
    private String username;
    private String newPassword;

    // getters & setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getNewPassword() { return newPassword; }
    public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
}
