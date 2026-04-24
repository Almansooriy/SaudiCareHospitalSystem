package services;

import backend.DatabaseManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentPatientService {

    // Get a list of appointments for a patient
   public List<Appointment> getAppointmentsForPatient(int patientId) {
    List<Appointment> appointments = new ArrayList<>();
    String sql = "SELECT a.Appointment_ID, a.Appointment_Time_Date, a.Status, " +
             "CONCAT(d.Fname, ' ', d.Lname) AS Doctor_Name " +
             "FROM appointment a JOIN doctor d ON a.Doctor_ID = d.Doctor_ID " +
             "WHERE a.Patient_ID = ?";


    try (Connection conn = DatabaseManager.connectToDatabase();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, patientId);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("Appointment_ID");
                String time = rs.getString("Appointment_Time_Date");
                String status = rs.getString("Status");
                String doctorName = rs.getString("Doctor_Name");

                appointments.add(new Appointment(id, time, status, doctorName));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return appointments;
}


    // Reschedule an appointment
   public boolean rescheduleAppointment(int appointmentId, String newDateTime) {
    String sql = "UPDATE appointment SET Appointment_Time_Date = ?, Status = 'Scheduled' WHERE Appointment_ID = ?";
    
    try (Connection conn = DatabaseManager.connectToDatabase();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
         
        stmt.setString(1, newDateTime);
        stmt.setInt(2, appointmentId);
        int rowsUpdated = stmt.executeUpdate();
        return rowsUpdated > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


    // Cancel an appointment
    public boolean cancelAppointment(int appointmentId) {
        String sql = "UPDATE appointment SET Status = 'Cancelled' WHERE Appointment_ID = ?";
        
        try (Connection conn = DatabaseManager.connectToDatabase();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, appointmentId);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static class Appointment {
    public int id;
    public String time;
    public String status;
    public String doctorName;

    public Appointment(int id, String time, String status, String doctorName) {
        this.id = id;
        this.time = time;
        this.status = status;
        this.doctorName = doctorName;
    }
}

}
