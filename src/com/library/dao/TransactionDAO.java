package com.library.dao;

import com.library.model.Transaction;
import com.library.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * TransactionDAO - Data Access Object for Transaction entity
 */
public class TransactionDAO implements GenericDAO<Transaction> {

    @Override
    public boolean create(Transaction transaction) {
        String sql = "INSERT INTO transactions (member_id, book_id, issue_date, due_date, status) " +
                     "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, transaction.getMemberId());
            stmt.setInt(2, transaction.getBookId());
            stmt.setDate(3, new java.sql.Date(transaction.getIssueDate().getTime()));
            stmt.setDate(4, new java.sql.Date(transaction.getDueDate().getTime()));
            stmt.setString(5, transaction.getStatus());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    transaction.setTransactionId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error creating transaction: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Transaction getById(int id) {
        String sql = "SELECT t.*, u.full_name as member_name, b.title as book_title " +
                     "FROM transactions t " +
                     "JOIN members m ON t.member_id = m.member_id " +
                     "JOIN users u ON m.user_id = u.user_id " +
                     "JOIN books b ON t.book_id = b.book_id " +
                     "WHERE t.transaction_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractTransactionFromResultSet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving transaction: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Transaction> getAll() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, u.full_name as member_name, b.title as book_title " +
                     "FROM transactions t " +
                     "JOIN members m ON t.member_id = m.member_id " +
                     "JOIN users u ON m.user_id = u.user_id " +
                     "JOIN books b ON t.book_id = b.book_id " +
                     "ORDER BY t.transaction_id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving all transactions: " + e.getMessage());
            e.printStackTrace();
        }
        return transactions;
    }

    @Override
    public boolean update(Transaction transaction) {
        String sql = "UPDATE transactions SET return_date = ?, fine_amount = ?, status = ? " +
                     "WHERE transaction_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            if (transaction.getReturnDate() != null) {
                stmt.setDate(1, new java.sql.Date(transaction.getReturnDate().getTime()));
            } else {
                stmt.setNull(1, Types.DATE);
            }
            stmt.setDouble(2, transaction.getFineAmount());
            stmt.setString(3, transaction.getStatus());
            stmt.setInt(4, transaction.getTransactionId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating transaction: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM transactions WHERE transaction_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting transaction: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Transaction> search(String keyword) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, u.full_name as member_name, b.title as book_title " +
                     "FROM transactions t " +
                     "JOIN members m ON t.member_id = m.member_id " +
                     "JOIN users u ON m.user_id = u.user_id " +
                     "JOIN books b ON t.book_id = b.book_id " +
                     "WHERE u.full_name LIKE ? OR b.title LIKE ? OR t.status LIKE ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + keyword + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searching transactions: " + e.getMessage());
            e.printStackTrace();
        }
        return transactions;
    }

    /**
     * Get transactions by member ID
     */
    public List<Transaction> getByMemberId(int memberId) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, u.full_name as member_name, b.title as book_title " +
                     "FROM transactions t " +
                     "JOIN members m ON t.member_id = m.member_id " +
                     "JOIN users u ON m.user_id = u.user_id " +
                     "JOIN books b ON t.book_id = b.book_id " +
                     "WHERE t.member_id = ? ORDER BY t.transaction_id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, memberId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving transactions by member: " + e.getMessage());
            e.printStackTrace();
        }
        return transactions;
    }

    /**
     * Get active (issued) transactions
     */
    public List<Transaction> getActiveTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, u.full_name as member_name, b.title as book_title " +
                     "FROM transactions t " +
                     "JOIN members m ON t.member_id = m.member_id " +
                     "JOIN users u ON m.user_id = u.user_id " +
                     "JOIN books b ON t.book_id = b.book_id " +
                     "WHERE t.status = 'ISSUED' ORDER BY t.due_date";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving active transactions: " + e.getMessage());
            e.printStackTrace();
        }
        return transactions;
    }

    /**
     * Get overdue transactions
     */
    public List<Transaction> getOverdueTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, u.full_name as member_name, b.title as book_title " +
                     "FROM transactions t " +
                     "JOIN members m ON t.member_id = m.member_id " +
                     "JOIN users u ON m.user_id = u.user_id " +
                     "JOIN books b ON t.book_id = b.book_id " +
                     "WHERE t.status = 'ISSUED' AND t.due_date < CURDATE() " +
                     "ORDER BY t.due_date";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving overdue transactions: " + e.getMessage());
            e.printStackTrace();
        }
        return transactions;
    }

    /**
     * Helper method to extract Transaction object from ResultSet
     */
    private Transaction extractTransactionFromResultSet(ResultSet rs) throws SQLException {
        Transaction transaction = new Transaction();
        transaction.setTransactionId(rs.getInt("transaction_id"));
        transaction.setMemberId(rs.getInt("member_id"));
        transaction.setBookId(rs.getInt("book_id"));
        transaction.setIssueDate(rs.getDate("issue_date"));
        transaction.setDueDate(rs.getDate("due_date"));
        transaction.setReturnDate(rs.getDate("return_date"));
        transaction.setFineAmount(rs.getDouble("fine_amount"));
        transaction.setStatus(rs.getString("status"));
        
        // Set additional fields for display
        transaction.setMemberName(rs.getString("member_name"));
        transaction.setBookTitle(rs.getString("book_title"));
        
        return transaction;
    }
}
