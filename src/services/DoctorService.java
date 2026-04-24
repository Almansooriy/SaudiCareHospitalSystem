package services;

import backend.DatabaseManager;
import backend.Doctor;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DoctorService {

    public static Doctor login(String username, String password) {
        Doctor doctor = null;

        try (Connection conn = DatabaseManager.connectToDatabase()) {
            // If your schema does not have Username and Password, you should modify this query
            String sql = "SELECT * FROM doctor WHERE Username = ? AND Password = ?";  // Assuming 'Email' and 'Password' are used for login
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, username);
                stmt.setString(2, password);

                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        doctor = new Doctor(
                                rs.getInt("Doctor_ID"),
                                rs.getString("Fname"),
                                rs.getString("Lname"),
                                rs.getString("Gender"),
                                rs.getString("Phone_no"),
                                rs.getString("Email"),
                                rs.getDate("B_Date"),
                                rs.getDouble("Salary"),
                                rs.getString("Specialization"),
                                rs.getString("Work_Shift")
                        );
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doctor;  // Return null if no match is found
    }

    // Method to fetch Doctor by ID
    public static Doctor fetchDoctorById(int doctorId) {
        Doctor doctor = null;

        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT * FROM doctor WHERE Doctor_ID = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, doctorId);

                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        doctor = new Doctor(
                                rs.getInt("Doctor_ID"),
                                rs.getString("Fname"),
                                rs.getString("Lname"),
                                rs.getString("Gender"),
                                rs.getString("Phone_no"),
                                rs.getString("Email"),
                                rs.getDate("B_Date"),
                                rs.getDouble("Salary"),
                                rs.getString("Specialization"),
                                rs.getString("Work_Shift")
                        );
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctor;  // Return null if no doctor is found with the provided ID
    }

  
    
  public static List<Map<String, Object>> getAllPatientsWithAppointments(int doctorId) {
    List<Map<String, Object>> patientList = new ArrayList<>();

    String sql = "SELECT DISTINCT p.* " +
                 "FROM Patient p " +
                 "JOIN Appointment a ON p.Patient_ID = a.Patient_ID " +
                 "WHERE a.Doctor_ID = ? AND a.Status = 'Scheduled'";

    try (Connection conn = DatabaseManager.connectToDatabase();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, doctorId);

        try (ResultSet rs = stmt.executeQuery()) {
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
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return patientList;
}





    public static ResultSet viewPatientRecord(int patientId) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT * FROM Patient_Record WHERE Patient_ID = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            return stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    

    public static ResultSet viewDoctorProfile(int doctorId) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT * FROM Doctor WHERE Doctor_ID = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorId);
            return stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ResultSet searchDoctorById(int doctorId) {
    try {
        Connection conn = DatabaseManager.connectToDatabase();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM doctor WHERE Doctor_ID = ?");
        stmt.setInt(1, doctorId);
        return stmt.executeQuery();
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}


    public static boolean deleteDoctor(int doctorId) {
        try {
            Connection conn = conn = DatabaseManager.connectToDatabase();
            String query = "DELETE FROM doctor WHERE Doctor_ID = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, doctorId);
            int rowsAffected = pstmt.executeUpdate();
            conn.close();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Method to update doctor information
    public static boolean updateDoctor(
            int doctorId,
            String fname,
            String lname,
            String birthDate,
            String gender,
            String specialization,
            String workShift,
            double salary,
            String phoneNumber,
            String email
    ) {
        try {
            // Connect to the database
            Connection conn = DatabaseManager.connectToDatabase();
            if (conn == null) {
                System.out.println("Database connection failed");
                return false;
            }

            // Prepare the SQL query
            String query = "UPDATE doctor SET Fname = ?, Lname = ?, B_Date = ?, Gender = ?, "
                    + "Specialization = ?, Work_Shift = ?, Salary = ?, Phone_no = ?, Email = ? "
                    + "WHERE Doctor_ID = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);

            // Set parameters
            pstmt.setString(1, fname);
            pstmt.setString(2, lname);
            pstmt.setString(3, birthDate); // Format: yyyy-MM-dd
            pstmt.setString(4, gender);
            pstmt.setString(5, specialization);
            pstmt.setString(6, workShift);
            pstmt.setDouble(7, salary);
            pstmt.setString(8, phoneNumber);
            pstmt.setString(9, email);
            pstmt.setInt(10, doctorId);

            // Execute the update
            int rowsAffected = pstmt.executeUpdate();
            conn.close();

            // Log success or failure
            if (rowsAffected > 0) {
                System.out.println("Doctor details updated successfully!");
                return true;
            } else {
                System.out.println("No rows were updated. Maybe the Doctor_ID does not exist.");
                return false;
            }
        } catch (Exception e) {
            // Print exception details for debugging
            e.printStackTrace();
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
    
    ////////////////////////////patient_record////////////////////////////
    
  public static Integer getPatientById(int patientId) {
    Integer foundId = null;
    try (Connection conn = DatabaseManager.connectToDatabase()) {
        String sql = "SELECT Patient_ID FROM patient WHERE Patient_ID = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, patientId);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            foundId = rs.getInt("Patient_ID");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return foundId;
}


    
    public static Map<String, Object> getFullPatientRecord(int patientId) {
    Map<String, Object> record = new HashMap<>();
    String sql = "SELECT p.Patient_ID, p.Fname, p.Lname, p.Gender, p.DOB, " +
                 "r.Medical_History, r.Family_History, r.Diagnosis, r.Current_Medicine " +
                 "FROM patient p LEFT JOIN patient_record r ON p.Patient_ID = r.Patient_ID " +
                 "WHERE p.Patient_ID = ?";

    try (Connection conn = DatabaseManager.connectToDatabase();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, patientId);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            record.put("Patient_ID", rs.getInt("Patient_ID"));
            record.put("Fname", rs.getString("Fname"));
            record.put("Lname", rs.getString("Lname"));
            record.put("Gender", rs.getString("Gender"));
            record.put("DOB", rs.getDate("DOB"));
            record.put("Medical_History", rs.getString("Medical_History"));
            record.put("Family_History", rs.getString("Family_History"));
            record.put("Diagnosis", rs.getString("Diagnosis"));
            record.put("Current_Medicine", rs.getString("Current_Medicine"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return record;
}

    
    public static boolean updatePatientRecord(int patientId, String medicalHistory, String familyHistory, String diagnosis, String currentMedicine) {
    try (Connection conn = DatabaseManager.connectToDatabase()) {
        // Check if a record already exists
        String checkSql = "SELECT * FROM patient_record WHERE Patient_ID = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkSql);
        checkStmt.setInt(1, patientId);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            // Update existing record
            String updateSql = "UPDATE patient_record SET Medical_History = ?, Family_History = ?, Diagnosis = ?, Current_Medicine = ? WHERE Patient_ID = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setString(1, medicalHistory);
            updateStmt.setString(2, familyHistory);
            updateStmt.setString(3, diagnosis);
            updateStmt.setString(4, currentMedicine);
            updateStmt.setInt(5, patientId);
            updateStmt.executeUpdate();
        } else {
            // Insert new record
            String insertSql = "INSERT INTO patient_record (Patient_ID, Medical_History, Family_History, Diagnosis, Current_Medicine) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setInt(1, patientId);
            insertStmt.setString(2, medicalHistory);
            insertStmt.setString(3, familyHistory);
            insertStmt.setString(4, diagnosis);
            insertStmt.setString(5, currentMedicine);
            insertStmt.executeUpdate();
        }

        return true;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    public static Integer getLatestAppointmentId(int doctorId, int patientId) {
    Integer id = null;
    try (Connection conn = DatabaseManager.connectToDatabase();
         PreparedStatement stmt = conn.prepareStatement(
             "SELECT Appointment_ID FROM appointment " +
             "WHERE Doctor_ID = ? AND Patient_ID = ? " +
             "ORDER BY Appointment_Time_Date DESC LIMIT 1")) {

        stmt.setInt(1, doctorId);
        stmt.setInt(2, patientId);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            id = rs.getInt("Appointment_ID");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return id;
}


}
