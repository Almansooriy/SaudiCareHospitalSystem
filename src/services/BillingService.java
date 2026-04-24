package services;

import backend.DatabaseManager;
import java.math.BigDecimal;
import java.sql.*;

public class BillingService {

    // Create or update bill (only one row per patient)
    public void createOrUpdateBill(int patientId, BigDecimal totalAmount) {
        if (billExists(patientId)) {
            String updateSql = "UPDATE bill SET Amount = ?, Bill_Date = CURDATE() WHERE Patient_ID = ? AND Status = 'unpaid'";
            try (Connection conn = DatabaseManager.connectToDatabase();
                 PreparedStatement stmt = conn.prepareStatement(updateSql)) {
                stmt.setBigDecimal(1, totalAmount);
                stmt.setInt(2, patientId);
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            String insertSql = "INSERT INTO bill (Patient_ID, Status, Amount, Bill_Date) VALUES (?, 'unpaid', ?, CURDATE())";
            try (Connection conn = DatabaseManager.connectToDatabase();
                 PreparedStatement stmt = conn.prepareStatement(insertSql)) {
                stmt.setInt(1, patientId);
                stmt.setBigDecimal(2, totalAmount);
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public String getBillStatus(int patientId) {
        String sql = "SELECT Status FROM bill WHERE Patient_ID = ? ORDER BY Bill_Date DESC LIMIT 1";
        try (Connection conn = DatabaseManager.connectToDatabase();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("Status");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "No Bill Found";
    }

    public void updateBillStatusToPaid(int patientId) {
        String query = "UPDATE bill SET status = 'Paid', Payment_Date = CURDATE() WHERE patient_id = ? AND status = 'unpaid'";
        try (Connection conn = DatabaseManager.connectToDatabase();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, patientId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean billExists(int patientId) {
        String sql = "SELECT COUNT(*) FROM bill WHERE Patient_ID = ? AND Status = 'unpaid'";
        try (Connection conn = DatabaseManager.connectToDatabase();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
