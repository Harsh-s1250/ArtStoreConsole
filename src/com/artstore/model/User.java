package com.artstore.model;

import java.time.LocalDateTime;

import com.artstore.enums.UserRole;

public class User {

    private int userId;
    private String name;
    private String email;
    private String password;
    private String phone;
    private UserRole role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Default Constructor
    public User() {
        super();
    }

    // Constructor for Registration
    public User(String name, String email, String password, String phone, UserRole role) {
        super();
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.role = role;
    }

    // Full Constructor
    public User(int userId, String name, String email, String password, String phone, UserRole role,
            LocalDateTime createdAt, LocalDateTime updatedAt) {
        super();
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.role = role;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "User [userId=" + userId +
                ", name=" + name +
                ", email=" + email +
                ", phone=" + phone +
                ", role=" + role +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt + "]";
    }
}