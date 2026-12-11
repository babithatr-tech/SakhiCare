package com.womenshealth.model;

public abstract class User {

    // Encapsulation: private data members
    private int id;
    private String fullName;
    private String email;
    private String passwordHash;

    // Constructor
    public User(int id, String fullName, String email, String passwordHash) {
        setId(id);
        setFullName(fullName);
        setEmail(email);
        setPasswordHash(passwordHash);
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password hash cannot be empty");
        }
        this.passwordHash = passwordHash;
    }

    // Abstract methods
    public abstract String getRole();

    public abstract String getDashboardPath();
}