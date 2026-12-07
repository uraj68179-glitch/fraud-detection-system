package com.fraud.db;

import com.fraud.model.Transaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public boolean validateAdmin(String username, String password) {
        String sql = "SELECT id FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int countRecentTransactions(String accountId) {
        String sql = "SELECT COUNT(*) FROM transactions WHERE account_id = ? AND created_at >= NOW() - INTERVAL 10 MINUTE";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public boolean saveTransaction(Transaction txn) {
        String sql = "INSERT INTO transactions (txn_id, account_id, amount, location, risk_score, status, alert_message) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, txn.getTxnId());
            ps.setString(2, txn.getAccountId());
            ps.setDouble(3, txn.getAmount());
            ps.setString(4, txn.getLocation());
            ps.setInt(5, txn.getRiskScore());
            ps.setString(6, txn.getStatus());
            ps.setString(7, txn.getAlertMessage());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Transaction> getAllTransactions() {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY created_at DESC LIMIT 50";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Transaction t = new Transaction();
                t.setTxnId(rs.getString("txn_id"));
                t.setAccountId(rs.getString("account_id"));
                t.setAmount(rs.getDouble("amount"));
                t.setLocation(rs.getString("location"));
                t.setRiskScore(rs.getInt("risk_score"));
                t.setStatus(rs.getString("status"));
                t.setAlertMessage(rs.getString("alert_message"));
                t.setCreatedAt(rs.getString("created_at"));
                list.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}