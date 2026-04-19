package com.library.dao;

import com.library.model.Member;
import com.library.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MemberDAO - Data Access Object for Member entity
 */
public class MemberDAO implements GenericDAO<Member> {

    @Override
    public boolean create(Member member) {
        String sql = "INSERT INTO members (user_id, membership_type, membership_date, " +
                     "expiry_date, status, address) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, member.getUserId());
            stmt.setString(2, member.getMembershipType());
            stmt.setDate(3, new java.sql.Date(member.getMembershipDate().getTime()));
            stmt.setDate(4, new java.sql.Date(member.getExpiryDate().getTime()));
            stmt.setString(5, member.getStatus());
            stmt.setString(6, member.getAddress());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    member.setMemberId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error creating member: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Member getById(int id) {
        String sql = "SELECT m.*, u.full_name, u.email, u.phone FROM members m " +
                     "JOIN users u ON m.user_id = u.user_id WHERE m.member_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractMemberFromResultSet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving member: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Member> getAll() {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT m.*, u.full_name, u.email, u.phone FROM members m " +
                     "JOIN users u ON m.user_id = u.user_id ORDER BY m.member_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                members.add(extractMemberFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving all members: " + e.getMessage());
            e.printStackTrace();
        }
        return members;
    }

    @Override
    public boolean update(Member member) {
        String sql = "UPDATE members SET membership_type = ?, membership_date = ?, " +
                     "expiry_date = ?, status = ?, address = ? WHERE member_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, member.getMembershipType());
            stmt.setDate(2, new java.sql.Date(member.getMembershipDate().getTime()));
            stmt.setDate(3, new java.sql.Date(member.getExpiryDate().getTime()));
            stmt.setString(4, member.getStatus());
            stmt.setString(5, member.getAddress());
            stmt.setInt(6, member.getMemberId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating member: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM members WHERE member_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting member: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Member> search(String keyword) {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT m.*, u.full_name, u.email, u.phone FROM members m " +
                     "JOIN users u ON m.user_id = u.user_id " +
                     "WHERE u.full_name LIKE ? OR u.email LIKE ? OR m.membership_type LIKE ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + keyword + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                members.add(extractMemberFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searching members: " + e.getMessage());
            e.printStackTrace();
        }
        return members;
    }

    /**
     * Get member by user ID
     */
    public Member getByUserId(int userId) {
        String sql = "SELECT m.*, u.full_name, u.email, u.phone FROM members m " +
                     "JOIN users u ON m.user_id = u.user_id WHERE m.user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractMemberFromResultSet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving member by user ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Get active members
     */
    public List<Member> getActiveMembers() {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT m.*, u.full_name, u.email, u.phone FROM members m " +
                     "JOIN users u ON m.user_id = u.user_id WHERE m.status = 'ACTIVE' " +
                     "ORDER BY m.member_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                members.add(extractMemberFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving active members: " + e.getMessage());
            e.printStackTrace();
        }
        return members;
    }

    /**
     * Helper method to extract Member object from ResultSet
     */
    private Member extractMemberFromResultSet(ResultSet rs) throws SQLException {
        Member member = new Member();
        member.setMemberId(rs.getInt("member_id"));
        member.setUserId(rs.getInt("user_id"));
        member.setMembershipType(rs.getString("membership_type"));
        member.setMembershipDate(rs.getDate("membership_date"));
        member.setExpiryDate(rs.getDate("expiry_date"));
        member.setStatus(rs.getString("status"));
        member.setAddress(rs.getString("address"));
        
        // Set Person fields
        member.setFullName(rs.getString("full_name"));
        member.setEmail(rs.getString("email"));
        member.setPhone(rs.getString("phone"));
        
        return member;
    }
}
