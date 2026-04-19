package com.library.model;

import java.util.Date;

/**
 * Book class representing library books
 * Demonstrates: Encapsulation, Constructor overloading
 */
public class Book {
    private int bookId;
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private String category;
    private int copiesAvailable;
    private int totalCopies;
    private int publicationYear;
    private Date createdAt;

    // Default Constructor
    public Book() {
    }

    // Parameterized Constructor
    public Book(String isbn, String title, String author, String publisher, 
                String category, int copiesAvailable, int totalCopies, int publicationYear) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.category = category;
        this.copiesAvailable = copiesAvailable;
        this.totalCopies = totalCopies;
        this.publicationYear = publicationYear;
    }

    // Overloaded Constructor (Method Overloading)
    public Book(String isbn, String title, String author, int totalCopies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.copiesAvailable = totalCopies;
    }

    // Business logic methods
    public boolean isAvailable() {
        return copiesAvailable > 0;
    }

    public void issueBook() {
        if (copiesAvailable > 0) {
            copiesAvailable--;
        }
    }

    public void returnBook() {
        if (copiesAvailable < totalCopies) {
            copiesAvailable++;
        }
    }

    // Display book information
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("Book Information");
        System.out.println("========================================");
        System.out.println("Book ID: " + bookId);
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + publisher);
        System.out.println("Category: " + category);
        System.out.println("Publication Year: " + publicationYear);
        System.out.println("Available Copies: " + copiesAvailable + "/" + totalCopies);
        System.out.println("========================================");
    }

    // Getters and Setters (Encapsulation)
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getCopiesAvailable() {
        return copiesAvailable;
    }

    public void setCopiesAvailable(int copiesAvailable) {
        this.copiesAvailable = copiesAvailable;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookId=" + bookId +
                ", isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", available=" + copiesAvailable +
                '/' + totalCopies +
                '}';
    }
}
