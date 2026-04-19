package com.library.model;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * Transaction class representing book issue/return transactions
 * Demonstrates: Encapsulation, Business Logic
 */
public class Transaction {
    private int transactionId;
    private int memberId;
    private int bookId;
    private Date issueDate;
    private Date dueDate;
    private Date returnDate;
    private double fineAmount;
    private String status; // ISSUED, RETURNED, OVERDUE
    
    // For display purposes
    private String memberName;
    private String bookTitle;

    // Constants
    private static final double FINE_PER_DAY = 10.0;

    // Default Constructor
    public Transaction() {
    }

    // Parameterized Constructor
    public Transaction(int memberId, int bookId, Date issueDate, Date dueDate) {
        this.memberId = memberId;
        this.bookId = bookId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.status = "ISSUED";
        this.fineAmount = 0.0;
    }

    // Business logic methods
    public double calculateFine() {
        if (returnDate != null && returnDate.after(dueDate)) {
            long diffInMillies = returnDate.getTime() - dueDate.getTime();
            long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
            return diffInDays * FINE_PER_DAY;
        } else if (returnDate == null && new Date().after(dueDate)) {
            long diffInMillies = new Date().getTime() - dueDate.getTime();
            long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
            return diffInDays * FINE_PER_DAY;
        }
        return 0.0;
    }

    public boolean isOverdue() {
        return returnDate == null && new Date().after(dueDate);
    }

    public void returnBook() {
        this.returnDate = new Date();
        this.fineAmount = calculateFine();
        this.status = this.fineAmount > 0 ? "RETURNED" : "RETURNED";
    }

    // Display transaction information
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("Transaction Information");
        System.out.println("========================================");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Member ID: " + memberId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Due Date: " + dueDate);
        System.out.println("Return Date: " + (returnDate != null ? returnDate : "Not Returned"));
        System.out.println("Status: " + status);
        System.out.println("Fine Amount: ₹" + fineAmount);
        System.out.println("========================================");
    }

    // Getters and Setters
    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", status='" + status + '\'' +
                ", issueDate=" + issueDate +
                ", dueDate=" + dueDate +
                ", fine=" + fineAmount +
                '}';
    }
}
