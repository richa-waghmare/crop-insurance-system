package com.pmfby.dao;

import com.pmfby.model.Farmer;
import com.pmfby.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Farmer operations
 */
public class FarmerDAO {

    /**
     * Create a new farmer
     */
    public static int createFarmer(Farmer farmer) throws SQLException {
        String sql = "INSERT INTO farmers (name, aadhar_number, phone_number, email, village, district, state, " +
                "bank_account, ifsc_code, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, farmer.getName());
            stmt.setString(2, farmer.getAadharNumber());
            stmt.setString(3, farmer.getPhoneNumber());
            stmt.setString(4, farmer.getEmail());
            stmt.setString(5, farmer.getVillage());
            stmt.setString(6, farmer.getDistrict());
            stmt.setString(7, farmer.getState());
            stmt.setString(8, farmer.getBankAccount());
            stmt.setString(9, farmer.getIfscCode());
            stmt.setString(10, "ACTIVE");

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
     * Get farmer by ID
     */
    public static Farmer getFarmerById(int farmerId) throws SQLException {
        String sql = "SELECT * FROM farmers WHERE farmer_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, farmerId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFarmer(rs);
                }
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return null;
    }

    /**
     * Get farmer by Aadhar number
     */
    public static Farmer getFarmerByAadhar(String aadharNumber) throws SQLException {
        String sql = "SELECT * FROM farmers WHERE aadhar_number = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, aadharNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFarmer(rs);
                }
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return null;
    }

    /**
     * Get all active farmers
     */
    public static List<Farmer> getAllActiveFarmers() throws SQLException {
        String sql = "SELECT * FROM farmers WHERE status = 'ACTIVE' ORDER BY name";
        List<Farmer> farmers = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                farmers.add(mapResultSetToFarmer(rs));
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return farmers;
    }

    /**
     * Update farmer information
     */
    public static boolean updateFarmer(Farmer farmer) throws SQLException {
        String sql = "UPDATE farmers SET name = ?, phone_number = ?, email = ?, village = ?, " +
                "district = ?, state = ?, bank_account = ?, ifsc_code = ? WHERE farmer_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, farmer.getName());
            stmt.setString(2, farmer.getPhoneNumber());
            stmt.setString(3, farmer.getEmail());
            stmt.setString(4, farmer.getVillage());
            stmt.setString(5, farmer.getDistrict());
            stmt.setString(6, farmer.getState());
            stmt.setString(7, farmer.getBankAccount());
            stmt.setString(8, farmer.getIfscCode());
            stmt.setInt(9, farmer.getFarmerId());
            return stmt.executeUpdate() > 0;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    /**
     * Get farmers by state and district
     */
    public static List<Farmer> getFarmersByLocation(String state, String district) throws SQLException {
        String sql = "SELECT * FROM farmers WHERE state = ? AND district = ? AND status = 'ACTIVE' ORDER BY name";
        List<Farmer> farmers = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, state);
            stmt.setString(2, district);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    farmers.add(mapResultSetToFarmer(rs));
                }
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return farmers;
    }

    /**
     * Map ResultSet to Farmer object
     */
    private static Farmer mapResultSetToFarmer(ResultSet rs) throws SQLException {
        Farmer farmer = new Farmer();
        farmer.setFarmerId(rs.getInt("farmer_id"));
        farmer.setName(rs.getString("name"));
        farmer.setAadharNumber(rs.getString("aadhar_number"));
        farmer.setPhoneNumber(rs.getString("phone_number"));
        farmer.setEmail(rs.getString("email"));
        farmer.setVillage(rs.getString("village"));
        farmer.setDistrict(rs.getString("district"));
        farmer.setState(rs.getString("state"));
        farmer.setBankAccount(rs.getString("bank_account"));
        farmer.setIfscCode(rs.getString("ifsc_code"));
        farmer.setStatus(rs.getString("status"));
        return farmer;
    }
}
