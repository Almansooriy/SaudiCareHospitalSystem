package services;

import backend.Prescription;
import backend.DatabaseManager;

import java.sql.*;
import java.util.*;

public class MedicalRecordService {

    public Map<String, Object> getPatientRecord(int patientId) {
        Map<String, Object> record = new HashMap<>();
        String sql = "SELECT * FROM patient_record WHERE Patient_ID = ?";
        try (Connection con = DatabaseManager.connectToDatabase();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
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

    public boolean updatePatientRecord(int patientId, String medical, String family, String diagnosis, String current) {
        String sql = "REPLACE INTO patient_record (Patient_ID, Medical_History, Family_History, Diagnosis, Current_Medicine) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DatabaseManager.connectToDatabase();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, patientId);
            stmt.setString(2, medical);
            stmt.setString(3, family);
            stmt.setString(4, diagnosis);
            stmt.setString(5, current);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Prescription> getPrescriptionsForPatient(int patientId) {
        List<Prescription> prescriptions = new ArrayList<>();

        String sql
                = "SELECT "
                + "pr.Prescription_ID, "
                + "pr.Medicine_name, "
                + "pr.Quantity, "
                + "pr.Dosage, "
                + "pr.Issue_Date, "
                + "pr.Medication_Price, "
                + "CONCAT(d.Fname, ' ', d.Lname) AS Doctor_Name " + // Combining Fname and Lname into Doctor_Name
                "FROM prescription pr "
                + "JOIN appointment a ON a.Appointment_ID = pr.Appointment_ID "
                + "JOIN doctor d ON d.Doctor_ID = a.Doctor_ID " + // Joining the doctor table
                "WHERE a.Patient_ID = ? "
                + "ORDER BY pr.Issue_Date DESC";

        try (Connection conn = DatabaseManager.connectToDatabase();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Prescription p = new Prescription();
                p.setPrescriptionId(rs.getInt("Prescription_ID"));
                p.setMedicineName(rs.getString("Medicine_name"));
                p.setQuantity(rs.getInt("Quantity"));
                p.setDosage(rs.getString("Dosage"));
                p.setIssueDate(rs.getDate("Issue_Date"));
                p.setMedicationPrice(rs.getBigDecimal("Medication_Price"));
                p.setDoctorName(rs.getString("Doctor_Name")); // Set doctor name
                prescriptions.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return prescriptions;
    }
    


    

}
