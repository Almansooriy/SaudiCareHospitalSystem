package services;

import backend.DatabaseManager;
import java.sql.*;

public class AccountService {
    
    public static int getAdminIdByCredentials(String username, String password) {
    int adminId = -1; // Default to -1 if no valid admin found
    try (Connection conn = DatabaseManager.connectToDatabase()) {
        String sql = "SELECT Admin_ID FROM Account WHERE Username = ? AND Password = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, username);
        stmt.setString(2, password);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            adminId = rs.getInt("Admin_ID");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return adminId;
}


    public static boolean login(String username, String password) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT * FROM Account WHERE Username = ? AND Password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean signup(String username, String password, int adminId) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "INSERT INTO Account (Username, Password, Admin_ID) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setInt(3, adminId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
