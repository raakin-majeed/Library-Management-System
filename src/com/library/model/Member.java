package com.library.model;

import java.util.Date;

/**
 * Member class representing library members
 * Demonstrates: Inheritance, Polymorphism
 */
public class Member extends Person {
    private int memberId;
    private int userId;
    private String membershipType; // STUDENT, FACULTY, PUBLIC
    private Date membershipDate;
    private Date expiryDate;
    private String status; // ACTIVE, SUSPENDED, EXPIRED
    private String address;

    // Default Constructor
    public Member() {
        super();
    }

    // Parameterized Constructor
    public Member(int userId, String membershipType, Date membershipDate, 
                  Date expiryDate, String address) {
        this.userId = userId;
        this.membershipType = membershipType;
        this.membershipDate = membershipDate;
        this.expiryDate = expiryDate;
        this.status = "ACTIVE";
        this.address = address;
    }

    // Overloaded Constructor
    public Member(int memberId, String fullName, String email, String membershipType, String status) {
        super(fullName, email, null);
        this.memberId = memberId;
        this.membershipType = membershipType;
        this.status = status;
    }

    // Override abstract method from Person
    @Override
    public String getRole() {
        return "MEMBER";
    }

    @Override
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("Member Information");
        System.out.println("========================================");
        System.out.println("Member ID: " + memberId);
        System.out.println("Full Name: " + getFullName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhone());
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Status: " + status);
        System.out.println("Membership Date: " + membershipDate);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Address: " + address);
        System.out.println("========================================");
    }

    // Business logic method
    public boolean isActive() {
        return "ACTIVE".equalsIgnoreCase(status);
    }

    public boolean isMembershipExpired() {
        return expiryDate != null && expiryDate.before(new Date());
    }

    // Getters and Setters
    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
        super.setId(memberId);
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public Date getMembershipDate() {
        return membershipDate;
    }

    public void setMembershipDate(Date membershipDate) {
        this.membershipDate = membershipDate;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Member{" +
                "memberId=" + memberId +
                ", fullName='" + getFullName() + '\'' +
                ", membershipType='" + membershipType + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
