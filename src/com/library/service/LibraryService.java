package com.library.service;

import com.library.dao.*;
import com.library.model.*;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * LibraryService - Business Logic Layer
 * Demonstrates: Service Layer Pattern, Business Logic Separation
 */
public class LibraryService {
    
    private UserDAO userDAO;
    private BookDAO bookDAO;
    private MemberDAO memberDAO;
    private TransactionDAO transactionDAO;

    public LibraryService() {
        this.userDAO = new UserDAO();
        this.bookDAO = new BookDAO();
        this.memberDAO = new MemberDAO();
        this.transactionDAO = new TransactionDAO();
    }

    // ========== User Management ==========
    
    public User authenticateUser(String username, String password) {
        return userDAO.authenticate(username, password);
    }

    public boolean registerUser(User user) {
        if (userDAO.usernameExists(user.getUsername())) {
            System.out.println("Username already exists!");
            return false;
        }
        return userDAO.create(user);
    }

    public List<User> getAllUsers() {
        return userDAO.getAll();
    }

    public boolean updateUser(User user) {
        return userDAO.update(user);
    }

    public boolean deleteUser(int userId) {
        return userDAO.delete(userId);
    }

    public List<User> searchUsers(String keyword) {
        return userDAO.search(keyword);
    }

    // ========== Book Management ==========
    
    public boolean addBook(Book book) {
        return bookDAO.create(book);
    }

    public Book getBookById(int bookId) {
        return bookDAO.getById(bookId);
    }

    public List<Book> getAllBooks() {
        return bookDAO.getAll();
    }

    public List<Book> getAvailableBooks() {
        return bookDAO.getAvailableBooks();
    }

    public boolean updateBook(Book book) {
        return bookDAO.update(book);
    }

    public boolean deleteBook(int bookId) {
        return bookDAO.delete(bookId);
    }

    public List<Book> searchBooks(String keyword) {
        return bookDAO.search(keyword);
    }

    public List<Book> getBooksByCategory(String category) {
        return bookDAO.getBooksByCategory(category);
    }

    // ========== Member Management ==========
    
    public boolean addMember(Member member) {
        return memberDAO.create(member);
    }

    public Member getMemberById(int memberId) {
        return memberDAO.getById(memberId);
    }

    public Member getMemberByUserId(int userId) {
        return memberDAO.getByUserId(userId);
    }

    public List<Member> getAllMembers() {
        return memberDAO.getAll();
    }

    public List<Member> getActiveMembers() {
        return memberDAO.getActiveMembers();
    }

    public boolean updateMember(Member member) {
        return memberDAO.update(member);
    }

    public boolean deleteMember(int memberId) {
        return memberDAO.delete(memberId);
    }

    public List<Member> searchMembers(String keyword) {
        return memberDAO.search(keyword);
    }

    // ========== Transaction Management ==========
    
    /**
     * Issue a book to a member
     */
    public boolean issueBook(int memberId, int bookId) {
        try {
            // Check if book is available
            Book book = bookDAO.getById(bookId);
            if (book == null) {
                System.out.println("Book not found!");
                return false;
            }
            
            if (!book.isAvailable()) {
                System.out.println("Book is not available!");
                return false;
            }

            // Check if member is active
            Member member = memberDAO.getById(memberId);
            if (member == null || !member.isActive()) {
                System.out.println("Member is not active!");
                return false;
            }

            // Create transaction
            Date issueDate = new Date();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(issueDate);
            calendar.add(Calendar.DAY_OF_MONTH, 14); // 14 days borrowing period
            Date dueDate = calendar.getTime();

            Transaction transaction = new Transaction(memberId, bookId, issueDate, dueDate);
            
            if (transactionDAO.create(transaction)) {
                // Update book availability
                book.setCopiesAvailable(book.getCopiesAvailable() - 1);
                bookDAO.update(book);
                System.out.println("Book issued successfully!");
                System.out.println("Due Date: " + dueDate);
                return true;
            }
        } catch (Exception e) {
            System.err.println("Error issuing book: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Return a book
     */
    public boolean returnBook(int transactionId) {
        try {
            Transaction transaction = transactionDAO.getById(transactionId);
            if (transaction == null) {
                System.out.println("Transaction not found!");
                return false;
            }

            if (!"ISSUED".equals(transaction.getStatus())) {
                System.out.println("Book already returned!");
                return false;
            }

            // Update transaction
            transaction.returnBook();
            
            if (transactionDAO.update(transaction)) {
                // Update book availability
                Book book = bookDAO.getById(transaction.getBookId());
                book.setCopiesAvailable(book.getCopiesAvailable() + 1);
                bookDAO.update(book);
                
                if (transaction.getFineAmount() > 0) {
                    System.out.println("Book returned with fine: ₹" + transaction.getFineAmount());
                } else {
                    System.out.println("Book returned successfully!");
                }
                return true;
            }
        } catch (Exception e) {
            System.err.println("Error returning book: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public List<Transaction> getAllTransactions() {
        return transactionDAO.getAll();
    }

    public List<Transaction> getActiveTransactions() {
        return transactionDAO.getActiveTransactions();
    }

    public List<Transaction> getOverdueTransactions() {
        return transactionDAO.getOverdueTransactions();
    }

    public List<Transaction> getTransactionsByMember(int memberId) {
        return transactionDAO.getByMemberId(memberId);
    }

    public List<Transaction> searchTransactions(String keyword) {
        return transactionDAO.search(keyword);
    }

    // ========== Statistics ==========
    
    public int getTotalBooks() {
        return bookDAO.getAll().size();
    }

    public int getTotalMembers() {
        return memberDAO.getAll().size();
    }

    public int getActiveTransactionsCount() {
        return transactionDAO.getActiveTransactions().size();
    }

    public int getOverdueTransactionsCount() {
        return transactionDAO.getOverdueTransactions().size();
    }
}
