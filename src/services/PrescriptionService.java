package services;

import backend.DatabaseManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionService {

    public static ResultSet viewPrescriptionsByPatient(int patientId) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT Prescription.* FROM Prescription JOIN Patient_Issues_Prescription ON Prescription.Prescription_ID = Patient_Issues_Prescription.Prescription_ID WHERE Patient_Issues_Prescription.Patient_ID = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            return stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static int getNextPrescriptionId() {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT MAX(Prescription_ID) AS max_id FROM Prescription";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("max_id") + 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1; // start from 1 if no records
    }

    public static double getMedicationPrice(String medicineName, int quantity) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT Medication_Price FROM Medication WHERE Medication_Name = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, medicineName);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                double unitPrice = rs.getDouble("Medication_Price");
                return unitPrice * quantity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public static boolean addPrescription(int prescriptionId, String medicineName, String dosage, int quantity, Date issueDate, double price, int doctorId, int patientId, int Appointment_ID) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            conn.setAutoCommit(false);

            // Insert into Prescription table
            String insertPrescription = "INSERT INTO Prescription (Prescription_ID, Medicine_Name, Dosage, Quantity, Issue_Date, Medication_Price ,Appointment_ID) VALUES (?, ?, ?, ?, ?, ?,?)";
            PreparedStatement ps1 = conn.prepareStatement(insertPrescription);
            ps1.setInt(1, prescriptionId);
            ps1.setString(2, medicineName);
            ps1.setString(3, dosage);
            ps1.setInt(4, quantity);
            ps1.setDate(5, issueDate);
            ps1.setDouble(6, price);
            ps1.setInt(7,Appointment_ID );

            ps1.executeUpdate();

            // Insert into Patient_Issues_Prescription
            String insertPatient = "INSERT INTO Patient_Issues_Prescription (Patient_ID, Prescription_ID) VALUES (?, ?)";
            PreparedStatement ps3 = conn.prepareStatement(insertPatient);
            ps3.setInt(1, patientId);
            ps3.setInt(2, prescriptionId);
            ps3.executeUpdate();

            conn.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static List<String> getAllMedicationNames() {
        List<String> names = new ArrayList<>();
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "SELECT Medication_Name FROM Medication";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                names.add(rs.getString("Medication_Name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return names;
    }

}
