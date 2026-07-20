package com.eventpass.platform.model;

public class User {
    // Private variables: Encapsulating data fields
    private Long id;
    private String name;
    private String email;
    private String role; // e.g., "CUSTOMER" or "ADMIN"

    // Default Constructor: Required by framework deserializers
    public User() {
    }

    // Parameterized Constructor: For easy object instantiation
    public User(Long id, String name, String email, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    // Getters and Setters: Controlled access to fields
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}