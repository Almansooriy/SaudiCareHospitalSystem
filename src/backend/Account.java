package backend;

import java.sql.*;

public class Account {
    private int accountNo;
    private String username;
    private String password;

    public Account(int accountNo, String username, String password) {
        this.accountNo = accountNo;
        this.username = username;
        this.password = password;
    }

    // Login Method
    public static boolean login(String username, String password) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT * FROM Account WHERE Username = ? AND Password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true if found
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Signup Method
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
