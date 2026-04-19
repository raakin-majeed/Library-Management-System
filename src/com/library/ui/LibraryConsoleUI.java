package com.library.ui;

import com.library.model.*;
import com.library.service.LibraryService;
import com.library.util.DatabaseConnection;
import com.library.util.InputValidator;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * LibraryConsoleUI - Console-based User Interface
 * Demonstrates: User Interface Layer, Input/Output Handling
 */
public class LibraryConsoleUI {
    
    private Scanner scanner;
    private LibraryService service;
    private User currentUser;
    private SimpleDateFormat dateFormat;

    public LibraryConsoleUI() {
        this.scanner = new Scanner(System.in);
        this.service = new LibraryService();
        this.dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    }

    public void start() {
        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║           DATABASE CONNECTION FAILED!                      ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            System.out.println("\nPlease ensure:");
            System.out.println("1. MySQL server is running");
            System.out.println("2. Database 'library_db' exists");
            System.out.println("3. Database credentials are correct in DatabaseConnection.java");
            System.out.println("4. MySQL JDBC driver is in classpath");
            return;
        }

        displayWelcome();
        
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                if ("ADMIN".equals(currentUser.getRole())) {
                    showAdminMenu();
                } else {
                    showMemberMenu();
                }
            }
        }
    }

    private void displayWelcome() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║          LIBRARY MANAGEMENT SYSTEM                         ║");
        System.out.println("║                  Version 1.0                               ║");
        System.out.println("║                                                            ║");
        System.out.println("║          Developed for Academic Assignment                 ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    private void showLoginMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    LOGIN MENU                              ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Login                                                  ║");
        System.out.println("║  2. Register New User                                      ║");
        System.out.println("║  3. Exit                                                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");

        int choice = getIntInput();
        scanner.nextLine(); // consume newline

        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                registerUser();
                break;
            case 3:
                System.out.println("\nThank you for using Library Management System!");
                DatabaseConnection.closeConnection();
                System.exit(0);
            default:
                System.out.println("\n❌ Invalid choice! Please try again.");
        }
    }

    private void login() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                      USER LOGIN                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        System.out.print("\nUsername: ");
        String username = scanner.nextLine().trim();
        
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        User user = service.authenticateUser(username, password);
        
        if (user != null) {
            currentUser = user;
            System.out.println("\n✅ Login successful!");
            System.out.println("Welcome, " + currentUser.getFullName() + " (" + currentUser.getRole() + ")");
            pressEnterToContinue();
        } else {
            System.out.println("\n❌ Invalid credentials! Please try again.");
            pressEnterToContinue();
        }
    }

    private void registerUser() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                  USER REGISTRATION                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.print("\nUsername (3-20 characters, alphanumeric): ");
        String username = scanner.nextLine().trim();
        
        if (!InputValidator.isValidUsername(username)) {
            System.out.println("\n❌ Invalid username format!");
            pressEnterToContinue();
            return;
        }

        System.out.print("Password (minimum 6 characters): ");
        String password = scanner.nextLine().trim();
        
        if (!InputValidator.isValidPassword(password)) {
            System.out.println("\n❌ Password must be at least 6 characters!");
            pressEnterToContinue();
            return;
        }

        System.out.print("Full Name: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        
        if (!InputValidator.isValidEmail(email)) {
            System.out.println("\n❌ Invalid email format!");
            pressEnterToContinue();
            return;
        }

        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();

        User user = new User(username, password, "MEMBER", fullName, email, phone);
        
        if (service.registerUser(user)) {
            System.out.println("\n✅ Registration successful! You can now login.");
        } else {
            System.out.println("\n❌ Registration failed! Username may already exist.");
        }
        pressEnterToContinue();
    }

    private void showAdminMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                   ADMIN DASHBOARD                          ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Book Management                                        ║");
        System.out.println("║  2. Member Management                                      ║");
        System.out.println("║  3. Transaction Management                                 ║");
        System.out.println("║  4. Reports & Statistics                                   ║");
        System.out.println("║  5. User Management                                        ║");
        System.out.println("║  6. Logout                                                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");

        int choice = getIntInput();
        scanner.nextLine();

        switch (choice) {
            case 1:
                bookManagementMenu();
                break;
            case 2:
                memberManagementMenu();
                break;
            case 3:
                transactionManagementMenu();
                break;
            case 4:
                showReportsMenu();
                break;
            case 5:
                userManagementMenu();
                break;
            case 6:
                logout();
                break;
            default:
                System.out.println("\n❌ Invalid choice!");
                pressEnterToContinue();
        }
    }

    private void showMemberMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                   MEMBER DASHBOARD                         ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Browse Books                                           ║");
        System.out.println("║  2. My Borrowed Books                                      ║");
        System.out.println("║  3. Search Books                                           ║");
        System.out.println("║  4. My Profile                                             ║");
        System.out.println("║  5. Logout                                                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");

        int choice = getIntInput();
        scanner.nextLine();

        switch (choice) {
            case 1:
                browseBooks();
                break;
            case 2:
                viewMyBorrowedBooks();
                break;
            case 3:
                searchBooks();
                break;
            case 4:
                viewMyProfile();
                break;
            case 5:
                logout();
                break;
            default:
                System.out.println("\n❌ Invalid choice!");
                pressEnterToContinue();
        }
    }

    // ========== Book Management ==========
    
    private void bookManagementMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                 BOOK MANAGEMENT                            ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Add New Book                                           ║");
        System.out.println("║  2. View All Books                                         ║");
        System.out.println("║  3. Update Book                                            ║");
        System.out.println("║  4. Delete Book                                            ║");
        System.out.println("║  5. Search Books                                           ║");
        System.out.println("║  6. Back to Main Menu                                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");

        int choice = getIntInput();
        scanner.nextLine();

        switch (choice) {
            case 1:
                addBook();
                break;
            case 2:
                viewAllBooks();
                break;
            case 3:
                updateBook();
                break;
            case 4:
                deleteBook();
                break;
            case 5:
                searchBooks();
                break;
            case 6:
                return;
            default:
                System.out.println("\n❌ Invalid choice!");
                pressEnterToContinue();
        }
    }

    private void addBook() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ADD NEW BOOK                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.print("\nISBN: ");
        String isbn = scanner.nextLine().trim();

        System.out.print("Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Author: ");
        String author = scanner.nextLine().trim();

        System.out.print("Publisher: ");
        String publisher = scanner.nextLine().trim();

        System.out.print("Category: ");
        String category = scanner.nextLine().trim();

        System.out.print("Total Copies: ");
        int totalCopies = getIntInput();
        scanner.nextLine();

        System.out.print("Publication Year: ");
        int year = getIntInput();
        scanner.nextLine();

        Book book = new Book(isbn, title, author, publisher, category, totalCopies, totalCopies, year);
        
        if (service.addBook(book)) {
            System.out.println("\n✅ Book added successfully! Book ID: " + book.getBookId());
        } else {
            System.out.println("\n❌ Failed to add book!");
        }
        pressEnterToContinue();
    }

    private void viewAllBooks() {
        List<Book> books = service.getAllBooks();
        displayBookList(books, "ALL BOOKS");
    }

    private void browseBooks() {
        List<Book> books = service.getAvailableBooks();
        displayBookList(books, "AVAILABLE BOOKS");
    }

    private void displayBookList(List<Book> books, String title) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                      " + title + "                                               ║");
        System.out.println("╠═════╦═══════════════╦═══════════════════════════════╦══════════════════════╦════════════╦═══════════════╣");
        System.out.println("║ ID  ║ ISBN          ║ Title                         ║ Author               ║ Category   ║ Available     ║");
        System.out.println("╠═════╬═══════════════╬═══════════════════════════════╬══════════════════════╬════════════╬═══════════════╣");
        
        if (books.isEmpty()) {
            System.out.println("║                                        No books found                                                      ║");
        } else {
            for (Book book : books) {
                System.out.printf("║ %-3d ║ %-13s ║ %-29s ║ %-20s ║ %-10s ║ %3d/%-3d       ║%n",
                    book.getBookId(),
                    truncate(book.getIsbn(), 13),
                    truncate(book.getTitle(), 29),
                    truncate(book.getAuthor(), 20),
                    truncate(book.getCategory(), 10),
                    book.getCopiesAvailable(),
                    book.getTotalCopies());
            }
        }
        
        System.out.println("╚═════╩═══════════════╩═══════════════════════════════╩══════════════════════╩════════════╩═══════════════╝");
        pressEnterToContinue();
    }

    private void updateBook() {
        System.out.print("\nEnter Book ID to update: ");
        int bookId = getIntInput();
        scanner.nextLine();

        Book book = service.getBookById(bookId);
        if (book == null) {
            System.out.println("\n❌ Book not found!");
            pressEnterToContinue();
            return;
        }

        book.displayInfo();

        System.out.print("\nNew Title (press Enter to keep current): ");
        String title = scanner.nextLine().trim();
        if (!title.isEmpty()) book.setTitle(title);

        System.out.print("New Author (press Enter to keep current): ");
        String author = scanner.nextLine().trim();
        if (!author.isEmpty()) book.setAuthor(author);

        System.out.print("New Total Copies (0 to keep current): ");
        int copies = getIntInput();
        scanner.nextLine();
        if (copies > 0) book.setTotalCopies(copies);

        if (service.updateBook(book)) {
            System.out.println("\n✅ Book updated successfully!");
        } else {
            System.out.println("\n❌ Failed to update book!");
        }
        pressEnterToContinue();
    }

    private void deleteBook() {
        System.out.print("\nEnter Book ID to delete: ");
        int bookId = getIntInput();
        scanner.nextLine();

        System.out.print("Are you sure you want to delete this book? (yes/no): ");
        String confirm = scanner.nextLine().trim();

        if ("yes".equalsIgnoreCase(confirm)) {
            if (service.deleteBook(bookId)) {
                System.out.println("\n✅ Book deleted successfully!");
            } else {
                System.out.println("\n❌ Failed to delete book!");
            }
        } else {
            System.out.println("\n❌ Deletion cancelled.");
        }
        pressEnterToContinue();
    }

    private void searchBooks() {
        System.out.print("\nEnter search keyword (title/author/ISBN): ");
        String keyword = scanner.nextLine().trim();

        List<Book> books = service.searchBooks(keyword);
        displayBookList(books, "SEARCH RESULTS");
    }

    // ========== Member Management ==========
    
    private void memberManagementMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║               MEMBER MANAGEMENT                            ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Add New Member                                         ║");
        System.out.println("║  2. View All Members                                       ║");
        System.out.println("║  3. Update Member                                          ║");
        System.out.println("║  4. Delete Member                                          ║");
        System.out.println("║  5. Search Members                                         ║");
        System.out.println("║  6. Back to Main Menu                                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");

        int choice = getIntInput();
        scanner.nextLine();

        switch (choice) {
            case 1:
                addMember();
                break;
            case 2:
                viewAllMembers();
                break;
            case 3:
                updateMember();
                break;
            case 4:
                deleteMember();
                break;
            case 5:
                searchMembers();
                break;
            case 6:
                return;
            default:
                System.out.println("\n❌ Invalid choice!");
                pressEnterToContinue();
        }
    }

    private void addMember() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                  ADD NEW MEMBER                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.print("\nUser ID (from users table): ");
        int userId = getIntInput();
        scanner.nextLine();

        System.out.println("\nMembership Types:");
        System.out.println("1. STUDENT");
        System.out.println("2. FACULTY");
        System.out.println("3. PUBLIC");
        System.out.print("Select type: ");
        int typeChoice = getIntInput();
        scanner.nextLine();

        String membershipType;
        switch (typeChoice) {
            case 1: membershipType = "STUDENT"; break;
            case 2: membershipType = "FACULTY"; break;
            case 3: membershipType = "PUBLIC"; break;
            default: membershipType = "PUBLIC";
        }

        System.out.print("Address: ");
        String address = scanner.nextLine().trim();

        Date membershipDate = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(membershipDate);
        calendar.add(Calendar.YEAR, 1);
        Date expiryDate = calendar.getTime();

        Member member = new Member(userId, membershipType, membershipDate, expiryDate, address);
        
        if (service.addMember(member)) {
            System.out.println("\n✅ Member added successfully! Member ID: " + member.getMemberId());
            System.out.println("Membership expires on: " + dateFormat.format(expiryDate));
        } else {
            System.out.println("\n❌ Failed to add member!");
        }
        pressEnterToContinue();
    }

    private void viewAllMembers() {
        List<Member> members = service.getAllMembers();
        displayMemberList(members, "ALL MEMBERS");
    }

    private void displayMemberList(List<Member> members, String title) {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                           " + title + "                                          ║");
        System.out.println("╠══════╦═══════════════════════╦══════════════════════════╦═══════════════╦═══════════╣");
        System.out.println("║ ID   ║ Name                  ║ Email                    ║ Type          ║ Status    ║");
        System.out.println("╠══════╬═══════════════════════╬══════════════════════════╬═══════════════╬═══════════╣");
        
        if (members.isEmpty()) {
            System.out.println("║                            No members found                                           ║");
        } else {
            for (Member member : members) {
                System.out.printf("║ %-4d ║ %-21s ║ %-24s ║ %-13s ║ %-9s ║%n",
                    member.getMemberId(),
                    truncate(member.getFullName(), 21),
                    truncate(member.getEmail(), 24),
                    member.getMembershipType(),
                    member.getStatus());
            }
        }
        
        System.out.println("╚══════╩═══════════════════════╩══════════════════════════╩═══════════════╩═══════════╝");
        pressEnterToContinue();
    }

    private void updateMember() {
        System.out.print("\nEnter Member ID to update: ");
        int memberId = getIntInput();
        scanner.nextLine();

        Member member = service.getMemberById(memberId);
        if (member == null) {
            System.out.println("\n❌ Member not found!");
            pressEnterToContinue();
            return;
        }

        member.displayInfo();

        System.out.print("\nNew Status (ACTIVE/SUSPENDED/EXPIRED, press Enter to keep current): ");
        String status = scanner.nextLine().trim();
        if (!status.isEmpty()) member.setStatus(status);

        if (service.updateMember(member)) {
            System.out.println("\n✅ Member updated successfully!");
        } else {
            System.out.println("\n❌ Failed to update member!");
        }
        pressEnterToContinue();
    }

    private void deleteMember() {
        System.out.print("\nEnter Member ID to delete: ");
        int memberId = getIntInput();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine().trim();

        if ("yes".equalsIgnoreCase(confirm)) {
            if (service.deleteMember(memberId)) {
                System.out.println("\n✅ Member deleted successfully!");
            } else {
                System.out.println("\n❌ Failed to delete member!");
            }
        }
        pressEnterToContinue();
    }

    private void searchMembers() {
        System.out.print("\nEnter search keyword: ");
        String keyword = scanner.nextLine().trim();

        List<Member> members = service.searchMembers(keyword);
        displayMemberList(members, "SEARCH RESULTS");
    }

    // ========== Transaction Management ==========
    
    private void transactionManagementMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║             TRANSACTION MANAGEMENT                         ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Issue Book                                             ║");
        System.out.println("║  2. Return Book                                            ║");
        System.out.println("║  3. View All Transactions                                  ║");
        System.out.println("║  4. View Active Transactions                               ║");
        System.out.println("║  5. View Overdue Transactions                              ║");
        System.out.println("║  6. Back to Main Menu                                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");

        int choice = getIntInput();
        scanner.nextLine();

        switch (choice) {
            case 1:
                issueBook();
                break;
            case 2:
                returnBook();
                break;
            case 3:
                viewAllTransactions();
                break;
            case 4:
                viewActiveTransactions();
                break;
            case 5:
                viewOverdueTransactions();
                break;
            case 6:
                return;
            default:
                System.out.println("\n❌ Invalid choice!");
                pressEnterToContinue();
        }
    }

    private void issueBook() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ISSUE BOOK                              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.print("\nMember ID: ");
        int memberId = getIntInput();
        scanner.nextLine();

        System.out.print("Book ID: ");
        int bookId = getIntInput();
        scanner.nextLine();

        if (service.issueBook(memberId, bookId)) {
            System.out.println("\n✅ Book issued successfully!");
        } else {
            System.out.println("\n❌ Failed to issue book!");
        }
        pressEnterToContinue();
    }

    private void returnBook() {
        System.out.print("\nEnter Transaction ID: ");
        int transactionId = getIntInput();
        scanner.nextLine();

        if (service.returnBook(transactionId)) {
            System.out.println("\n✅ Book returned successfully!");
        } else {
            System.out.println("\n❌ Failed to return book!");
        }
        pressEnterToContinue();
    }

    private void viewAllTransactions() {
        List<Transaction> transactions = service.getAllTransactions();
        displayTransactionList(transactions, "ALL TRANSACTIONS");
    }

    private void viewActiveTransactions() {
        List<Transaction> transactions = service.getActiveTransactions();
        displayTransactionList(transactions, "ACTIVE TRANSACTIONS");
    }

    private void viewOverdueTransactions() {
        List<Transaction> transactions = service.getOverdueTransactions();
        displayTransactionList(transactions, "OVERDUE TRANSACTIONS");
    }

    private void viewMyBorrowedBooks() {
        Member member = service.getMemberByUserId(currentUser.getUserId());
        if (member == null) {
            System.out.println("\n❌ You are not registered as a member!");
            pressEnterToContinue();
            return;
        }

        List<Transaction> transactions = service.getTransactionsByMember(member.getMemberId());
        displayTransactionList(transactions, "MY BORROWED BOOKS");
    }

    private void displayTransactionList(List<Transaction> transactions, String title) {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                " + title + "                                          ║");
        System.out.println("╠══════╦═════════════════╦════════════════════╦═════════════╦═════════════╦═══════════╦═══════════╣");
        System.out.println("║ ID   ║ Member          ║ Book               ║ Issue Date  ║ Due Date    ║ Status    ║ Fine (₹)  ║");
        System.out.println("╠══════╬═════════════════╬════════════════════╬═════════════╬═════════════╬═══════════╬═══════════╣");
        
        if (transactions.isEmpty()) {
            System.out.println("║                                  No transactions found                                            ║");
        } else {
            for (Transaction t : transactions) {
                System.out.printf("║ %-4d ║ %-15s ║ %-18s ║ %-11s ║ %-11s ║ %-9s ║ %9.2f ║%n",
                    t.getTransactionId(),
                    truncate(t.getMemberName(), 15),
                    truncate(t.getBookTitle(), 18),
                    dateFormat.format(t.getIssueDate()),
                    dateFormat.format(t.getDueDate()),
                    t.getStatus(),
                    t.getFineAmount());
            }
        }
        
        System.out.println("╚══════╩═════════════════╩════════════════════╩═════════════╩═════════════╩═══════════╩═══════════╝");
        pressEnterToContinue();
    }

    // ========== User Management ==========
    
    private void userManagementMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                USER MANAGEMENT                             ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. View All Users                                         ║");
        System.out.println("║  2. Search Users                                           ║");
        System.out.println("║  3. Delete User                                            ║");
        System.out.println("║  4. Back to Main Menu                                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");

        int choice = getIntInput();
        scanner.nextLine();

        switch (choice) {
            case 1:
                viewAllUsers();
                break;
            case 2:
                searchUsers();
                break;
            case 3:
                deleteUser();
                break;
            case 4:
                return;
            default:
                System.out.println("\n❌ Invalid choice!");
                pressEnterToContinue();
        }
    }

    private void viewAllUsers() {
        List<User> users = service.getAllUsers();
        System.out.println("\n╔═════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              ALL USERS                                          ║");
        System.out.println("╠══════╦═══════════════╦═══════════════════════╦══════════════════════════╦════════╣");
        System.out.println("║ ID   ║ Username      ║ Full Name             ║ Email                    ║ Role   ║");
        System.out.println("╠══════╬═══════════════╬═══════════════════════╬══════════════════════════╬════════╣");
        
        for (User user : users) {
            System.out.printf("║ %-4d ║ %-13s ║ %-21s ║ %-24s ║ %-6s ║%n",
                user.getUserId(),
                truncate(user.getUsername(), 13),
                truncate(user.getFullName(), 21),
                truncate(user.getEmail(), 24),
                user.getRole());
        }
        
        System.out.println("╚══════╩═══════════════╩═══════════════════════╩══════════════════════════╩════════╝");
        pressEnterToContinue();
    }

    private void searchUsers() {
        System.out.print("\nEnter search keyword: ");
        String keyword = scanner.nextLine().trim();

        List<User> users = service.searchUsers(keyword);
        System.out.println("\nFound " + users.size() + " user(s):");
        for (User user : users) {
            user.displayInfo();
        }
        pressEnterToContinue();
    }

    private void deleteUser() {
        System.out.print("\nEnter User ID to delete: ");
        int userId = getIntInput();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine().trim();

        if ("yes".equalsIgnoreCase(confirm)) {
            if (service.deleteUser(userId)) {
                System.out.println("\n✅ User deleted successfully!");
            } else {
                System.out.println("\n❌ Failed to delete user!");
            }
        }
        pressEnterToContinue();
    }

    // ========== Reports & Statistics ==========
    
    private void showReportsMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              REPORTS & STATISTICS                          ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.printf("║  Total Books: %-44d ║%n", service.getTotalBooks());
        System.out.printf("║  Total Members: %-42d ║%n", service.getTotalMembers());
        System.out.printf("║  Active Transactions: %-37d ║%n", service.getActiveTransactionsCount());
        System.out.printf("║  Overdue Transactions: %-36d ║%n", service.getOverdueTransactionsCount());
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        pressEnterToContinue();
    }

    private void viewMyProfile() {
        currentUser.displayInfo();
        
        Member member = service.getMemberByUserId(currentUser.getUserId());
        if (member != null) {
            member.displayInfo();
        }
        
        pressEnterToContinue();
    }

    // ========== Utility Methods ==========
    
    private void logout() {
        System.out.println("\n✅ Logged out successfully!");
        currentUser = null;
        pressEnterToContinue();
    }

    private int getIntInput() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (Exception e) {
                System.out.print("❌ Invalid input! Please enter a number: ");
                scanner.nextLine(); // clear buffer
            }
        }
    }

    private void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private String truncate(String str, int length) {
        if (str == null) return "";
        return str.length() <= length ? str : str.substring(0, length - 3) + "...";
    }

    public static void main(String[] args) {
        LibraryConsoleUI ui = new LibraryConsoleUI();
        ui.start();
    }
}
