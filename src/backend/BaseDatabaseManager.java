package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// Superclass containing common database operations
public class BaseDatabaseManager {
    protected static String user = "root";
    protected static String password = "ALmansoor*12";
    protected static String url = "jdbc:mysql://localhost:3306/SaudiCareHospitalSystem?zeroDateTimeBehavior=CONVERT_TO_NULL";
    protected static Connection connect;
    protected static PreparedStatement preparedStatement;

    // Method to establish connection to the database
    protected static Connection connectToDatabase() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
}
