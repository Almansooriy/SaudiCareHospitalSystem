package services;

import backend.DatabaseManager;
import backend.Patient;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class PatientService {
   // Method to fetch Patient by ID
    public static Patient fetchPatientById(int patientId) {
        Patient patient = null;

        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT * FROM Patient WHERE Patient_ID = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId); // Use the patientId
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Create a Patient object from the result set
                patient = new Patient(
                        rs.getInt("Patient_ID"),
                        rs.getString("Fname"),  // Changed column name to Fname
                        rs.getString("Lname"),  // Changed column name to Lname
                        rs.getString("Gender"),
                        rs.getString("Phone_no"),  // Changed column name to Phone_no
                        rs.getString("Email"),
                        rs.getDate("DOB"),  // Changed column name to DOB
                        rs.getString("Insurance"),
                        rs.getString("Insurance_ID"),
                        rs.getString("Username"),  // Add username from the Patient table
                        rs.getString("Password")   // Add password from the Patient table
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patient;
    }

    // Validate Patient login method
    public static Patient login(String username, String password) {
        Patient patient = null;

        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT * FROM Patient WHERE Username = ? AND Password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);  // In a real-world application, you should hash the password before checking

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // If the credentials match, create a Patient object with login info
                patient = new Patient(
                        rs.getInt("Patient_ID"),
                        rs.getString("Fname"),  // Changed column name to Fname
                        rs.getString("Lname"),  // Changed column name to Lname
                        rs.getString("Gender"),
                        rs.getString("Phone_no"),  // Changed column name to Phone_no
                        rs.getString("Email"),
                        rs.getDate("DOB"),  // Changed column name to DOB
                        rs.getString("Insurance"),
                        rs.getString("Insurance_ID"),
                        rs.getString("Username"),
                        rs.getString("Password")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patient; // Returns null if no match is found
    }

    public static boolean addPatient(String fname, String lname, String gender, String dob, String phone, String email,String Insurance,String Insurance_ID, String username, String password) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "INSERT INTO Patient (Fname, Lname, Gender, DOB, Phone_no, Email, Insurance, Insurance_ID, Username, Password) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, fname);
            stmt.setString(2, lname);
            stmt.setString(3, gender);
            stmt.setString(4, dob);
            stmt.setString(5, phone);
            stmt.setString(6, email);
            stmt.setString(7, Insurance); 
            stmt.setString(8, Insurance_ID);
            stmt.setString(9, username);
            stmt.setString(10, password);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean removePatient(int patientId) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "DELETE FROM Patient WHERE Patient_ID = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updatePatient(int patientId, String phone, String email, String insurance) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "UPDATE Patient SET Phone_no = ?, Email = ?, Insurance = ? WHERE Patient_ID = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, phone);
            stmt.setString(2, email);
            stmt.setString(3, insurance);
            stmt.setInt(4, patientId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static Map<Integer, String> getAllDoctors() {
        Map<Integer, String> doctors = new HashMap<>();
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT Doctor_ID, Fname, Lname FROM doctor";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("Doctor_ID");
                String fullName = rs.getString("Fname") + " " + rs.getString("Lname");
                doctors.put(id, fullName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doctors;
    }

    // Book an appointment
    public static boolean bookAppointment(int patientId, int doctorId, String dateTime) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "INSERT INTO appointment (Patient_ID, Doctor_ID, Appointment_Time_Date) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            stmt.setInt(2, doctorId);
            stmt.setString(3, dateTime); // Must be in 'YYYY-MM-DD HH:MM:SS' format
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isUsernameTaken(String username) {
    boolean exists = false;
    try {
        Connection conn = DatabaseManager.connectToDatabase(); // Make sure this returns a valid connection
        PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM patient WHERE username = ?");
        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            exists = rs.getInt(1) > 0;
        }
        rs.close();
        ps.close();
        conn.close();
    } catch (Exception e) {
        System.err.println("Error checking username: " + e.getMessage());
        e.printStackTrace();
    }
    return exists;
}

}
