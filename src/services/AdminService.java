package services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import backend.Admin;
import backend.DatabaseManager;
import java.sql.*;

public class AdminService {

    // ✅ Login validation method
    public static Admin fetchAdminById(int adminId) {
    Admin admin = null;
    try (Connection conn = DatabaseManager.connectToDatabase()) {
        String sql = "SELECT * FROM Administrator WHERE Admin_ID = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, adminId); // Use the adminId
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            // Create Admin object from the result set
            admin = new Admin(
                rs.getInt("Admin_ID"),
                rs.getString("Fname"),
                rs.getString("Lname"),
                rs.getString("AdGender"),
                rs.getString("AdPhone_no"),
                rs.getDate("AdBDate"),
                rs.getString("AdEmail"),
                rs.getString("AdName"), // Username
                rs.getString("Department"),
                rs.getDouble("Salary")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return admin;
}

    public static Admin validateLogin(String username, String password) {
        Admin admin = null;

        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT * FROM Account WHERE Username = ? AND Password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password); // In a real-world application, you should hash the password before checking

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // If the credentials match, create an Admin object
                admin = new Admin(
                    rs.getInt("Admin_ID"),
                    rs.getString("Fname"),
                    rs.getString("Lname"),
                    rs.getString("AdGender"),
                    rs.getString("AdPhone_no"),
                    rs.getDate("AdBDate"),
                    rs.getString("AdEmail"),
                    rs.getString("AdName"),  // Username
                    rs.getString("Department"),
                    rs.getDouble("Salary")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return admin; // Returns null if no match is found
    }
    
    public static boolean addDoctor(String fname, String lname, String gender, String phone,
                                String specialization, String workShift, String email,
                                double salary, java.sql.Date birthDate,
                                String username, String password) {
    String sql = "INSERT INTO Doctor (Fname, Lname, Gender, Phone_no, Specialization, Work_Shift, Email, Salary, B_Date, Username, Password) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = DatabaseManager.connectToDatabase();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, fname);
        stmt.setString(2, lname);
        stmt.setString(3, gender);
        stmt.setString(4, phone);
        stmt.setString(5, specialization);
        stmt.setString(6, workShift);
        stmt.setString(7, email);
        stmt.setDouble(8, salary);
        stmt.setDate(9, birthDate);  // Expect java.sql.Date
        stmt.setString(10, username);
        stmt.setString(11, password);

        int affectedRows = stmt.executeUpdate();
        return affectedRows > 0; // Return true if insert was successful

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    public static List<Map<String, Object>> getAllDoctors() {
    List<Map<String, Object>> doctorList = new ArrayList<>();

    String sql = "SELECT * FROM doctor";

    try (Connection conn = DatabaseManager.connectToDatabase();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Map<String, Object> doctor = new HashMap<>();
            doctor.put("ID", rs.getInt("Doctor_ID"));
            doctor.put("First Name", rs.getString("Fname"));
            doctor.put("Last Name", rs.getString("Lname"));
            doctor.put("Gender", rs.getString("Gender"));
            doctor.put("Phone", rs.getString("Phone_no"));
            doctor.put("Specialization", rs.getString("Specialization"));
            doctor.put("Work Shift", rs.getString("Work_Shift"));
            doctor.put("Email", rs.getString("Email"));
            doctor.put("Salary", rs.getDouble("Salary"));
            doctor.put("Birth Date", rs.getDate("B_Date"));
            doctor.put("Username", rs.getString("Username"));
            doctorList.add(doctor);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return doctorList;
}
    public static List<Map<String, Object>> getAllPatients() {
    List<Map<String, Object>> patientList = new ArrayList<>();

    String sql = "SELECT * FROM Patient";

    try (Connection conn = DatabaseManager.connectToDatabase();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Map<String, Object> patient = new HashMap<>();
            patient.put("Patient_ID", rs.getInt("Patient_ID"));
            patient.put("Fname", rs.getString("Fname"));
            patient.put("Lname", rs.getString("Lname"));
            patient.put("Gender", rs.getString("Gender"));
            patient.put("DOB", rs.getDate("DOB"));
            patient.put("Phone_no", rs.getString("Phone_no"));
            patient.put("Email", rs.getString("Email"));
            patient.put("Insurance", rs.getString("Insurance"));
            patient.put("Insurance_ID", rs.getString("Insurance_ID"));
            patient.put("Username", rs.getString("Username"));
            patientList.add(patient);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return patientList;
}

public static List<Map<String, Object>> getAllEmployees() {
    List<Map<String, Object>> employeeList = new ArrayList<>();

    String doctorQuery = "SELECT Doctor_ID AS ID, Fname, Lname, Gender, Phone_no, " +
            "Specialization, Work_Shift, Email, Salary, B_Date AS BirthDate, Username, 'Doctor' AS Role " +
            "FROM Doctor";

    String adminQuery = "SELECT Admin_ID AS ID, Fname, Lname, AdGender AS Gender, AdPhone_no AS Phone_no, " +
            "'N/A' AS Specialization, 'N/A' AS Work_Shift, AdEmail AS Email, Salary, AdBDate AS BirthDate, AdName AS Username, 'Administrator' AS Role " +
            "FROM Administrator";

    try (Connection conn = DatabaseManager.connectToDatabase()) {
        // Doctors
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(doctorQuery)) {
            while (rs.next()) {
                Map<String, Object> emp = new HashMap<>();
                emp.put("ID", rs.getInt("ID"));
                emp.put("First Name", rs.getString("Fname"));
                emp.put("Last Name", rs.getString("Lname"));
                emp.put("Gender", rs.getString("Gender"));
                emp.put("Phone", rs.getString("Phone_no"));
                emp.put("Specialization", rs.getString("Specialization"));
                emp.put("Work Shift", rs.getString("Work_Shift"));
                emp.put("Email", rs.getString("Email"));
                emp.put("Salary", rs.getDouble("Salary"));
                emp.put("Birth Date", rs.getDate("BirthDate"));
                emp.put("Username", rs.getString("Username"));
                emp.put("Role", rs.getString("Role"));
                employeeList.add(emp);
            }
        }

        // Administrators
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(adminQuery)) {
            while (rs.next()) {
                Map<String, Object> emp = new HashMap<>();
                emp.put("ID", rs.getInt("ID"));
                emp.put("First Name", rs.getString("Fname"));
                emp.put("Last Name", rs.getString("Lname"));
                emp.put("Gender", rs.getString("Gender"));
                emp.put("Phone", rs.getString("Phone_no"));
                emp.put("Specialization", rs.getString("Specialization")); // Will be "N/A"
                emp.put("Work Shift", rs.getString("Work_Shift")); // Will be "N/A"
                emp.put("Email", rs.getString("Email"));
                emp.put("Salary", rs.getDouble("Salary"));
                emp.put("Birth Date", rs.getDate("BirthDate"));
                emp.put("Username", rs.getString("Username"));
                emp.put("Role", rs.getString("Role"));
                employeeList.add(emp);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return employeeList;
}

    
}
