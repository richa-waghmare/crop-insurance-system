package com.pmfby.dao;

import com.pmfby.model.Claim;
import com.pmfby.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data Access Object for Claim operations
 */
public class ClaimDAO {

    /**
     * Create a new claim
     */
    public static int createClaim(Claim claim) throws SQLException {
        String sql = "INSERT INTO claims (policy_id, farmer_id, claim_number, claim_date, loss_type, " +
                "loss_description, estimated_loss_percentage, loss_amount, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, claim.getPolicyId());
            stmt.setInt(2, claim.getFarmerId());
            stmt.setString(3, claim.getClaimNumber());
            stmt.setDate(4, Date.valueOf(claim.getClaimDate()));
            stmt.setString(5, claim.getLossType());
            stmt.setString(6, claim.getLossDescription());
            stmt.setBigDecimal(7, claim.getEstimatedLossPercentage());
            stmt.setBigDecimal(8, claim.getLossAmount());
            stmt.setString(9, "SUBMITTED");

            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return -1;
    }

    /**
     * Get claim by ID
     */
    public static Claim getClaimById(int claimId) throws SQLException {
        String sql = "SELECT * FROM claims WHERE claim_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, claimId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToClaim(rs);
                }
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return null;
    }

    /**
     * Get claims by farmer ID
     */
    public static List<Claim> getClaimsByFarmerId(int farmerId) throws SQLException {
        String sql = "SELECT * FROM claims WHERE farmer_id = ? ORDER BY created_date DESC";
        List<Claim> claims = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, farmerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    claims.add(mapResultSetToClaim(rs));
                }
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return claims;
    }

    /**
     * Get all pending claims
     */
    public static List<Claim> getPendingClaims() throws SQLException {
        String sql = "SELECT * FROM claims WHERE status IN ('SUBMITTED', 'PENDING_ASSESSMENT', 'ASSESSED') " +
                "ORDER BY created_date ASC";
        List<Claim> claims = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    claims.add(mapResultSetToClaim(rs));
                }
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return claims;
    }

    /**
     * Update claim status
     */
    public static boolean updateClaimStatus(int claimId, String status) throws SQLException {
        String sql = "UPDATE claims SET status = ? WHERE claim_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, claimId);
            return stmt.executeUpdate() > 0;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    /**
     * Get claim statistics
     */
    public static Map<String, Object> getClaimStatistics() throws SQLException {
        String sql = "SELECT " +
                "COUNT(*) as total_claims, " +
                "SUM(CASE WHEN status = 'PAID' THEN 1 ELSE 0 END) as paid_claims, " +
                "SUM(CASE WHEN status IN ('SUBMITTED', 'PENDING_ASSESSMENT') THEN 1 ELSE 0 END) as pending_claims, " +
                "SUM(CASE WHEN status = 'REJECTED' THEN 1 ELSE 0 END) as rejected_claims, " +
                "SUM(loss_amount) as total_loss_amount, " +
                "SUM(CASE WHEN status = 'PAID' THEN loss_amount ELSE 0 END) as total_paid_amount " +
                "FROM claims";

        Map<String, Object> stats = new HashMap<>();
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                stats.put("totalClaims", rs.getInt("total_claims"));
                stats.put("paidClaims", rs.getInt("paid_claims"));
                stats.put("pendingClaims", rs.getInt("pending_claims"));
                stats.put("rejectedClaims", rs.getInt("rejected_claims"));
                stats.put("totalLossAmount", rs.getBigDecimal("total_loss_amount"));
                stats.put("totalPaidAmount", rs.getBigDecimal("total_paid_amount"));
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return stats;
    }

    /**
     * Get average claim processing days
     */
    public static int getAverageProcessingDays() throws SQLException {
        String sql = "SELECT AVG(DATEDIFF(approved_date, created_date)) as avg_days FROM claims " +
                "WHERE status = 'PAID' AND approved_date IS NOT NULL";

        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("avg_days");
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return 0;
    }

    /**
     * Map ResultSet to Claim object
     */
    private static Claim mapResultSetToClaim(ResultSet rs) throws SQLException {
        Claim claim = new Claim();
        claim.setClaimId(rs.getInt("claim_id"));
        claim.setPolicyId(rs.getInt("policy_id"));
        claim.setFarmerId(rs.getInt("farmer_id"));
        claim.setClaimNumber(rs.getString("claim_number"));
        claim.setClaimDate(rs.getDate("claim_date").toLocalDate());
        claim.setLossType(rs.getString("loss_type"));
        claim.setLossDescription(rs.getString("loss_description"));
        claim.setEstimatedLossPercentage(rs.getBigDecimal("estimated_loss_percentage"));
        claim.setLossAmount(rs.getBigDecimal("loss_amount"));
        claim.setStatus(rs.getString("status"));
        claim.setCreatedDate(rs.getDate("created_date").toLocalDate());
        return claim;
    }
}
