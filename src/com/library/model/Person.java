package com.library.model;

import java.util.Date;

/**
 * Abstract class representing a Person in the library system
 * Demonstrates: Abstraction, Encapsulation
 */
public abstract class Person {
    private int id;
    private String fullName;
    private String email;
    private String phone;
    private Date createdAt;

    // Constructor
    public Person() {
    }

    public Person(String fullName, String email, String phone) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
    }

    // Abstract method to be implemented by child classes
    public abstract String getRole();
    
    // Abstract method for displaying information
    public abstract void displayInfo();

    // Getters and Setters (Encapsulation)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
