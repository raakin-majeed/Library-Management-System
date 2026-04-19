package com.library.model;

/**
 * User class representing library users
 * Demonstrates: Inheritance, Encapsulation, Method Overriding
 */
public class User extends Person {
    private int userId;
    private String username;
    private String password;
    private String role; // ADMIN or MEMBER

    // Default Constructor
    public User() {
        super();
    }

    // Parameterized Constructor
    public User(String username, String password, String role, String fullName, String email, String phone) {
        super(fullName, email, phone);
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Overloaded Constructor (Method Overloading)
    public User(int userId, String username, String role, String fullName, String email) {
        super(fullName, email, null);
        this.userId = userId;
        this.username = username;
        this.role = role;
    }

    // Implementing abstract method (Method Overriding)
    @Override
    public String getRole() {
        return this.role;
    }

    @Override
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("User Information");
        System.out.println("========================================");
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Full Name: " + getFullName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhone());
        System.out.println("Role: " + role);
        System.out.println("========================================");
    }

    // Getters and Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
        super.setId(userId);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                '}';
    }
}
