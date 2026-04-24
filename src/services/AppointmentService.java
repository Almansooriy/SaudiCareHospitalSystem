package services;

import backend.DatabaseManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentService {

    // Appoinments
    public static List<String[]> showAppointments(int doctorId) {
        List<String[]> appointments = new ArrayList<>();
        String sql = "SELECT Appointment_ID, Patient_ID, Appointment_Time_Date, Status "
                + "FROM appointment WHERE Doctor_ID = ? ";

        try (Connection conn = DatabaseManager.connectToDatabase();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doctorId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    appointments.add(new String[]{
                        String.valueOf(rs.getInt("Appointment_ID")),
                        String.valueOf(rs.getInt("Patient_ID")),
                        rs.getString("Appointment_Time_Date"),
                        rs.getString("Status")
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointments;
    }

    public static boolean addAppointment(int doctorId, int patientId, String dateTime, String status) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "INSERT INTO appointment (Doctor_ID, Patient_ID, Appointment_Time_Date, Status) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorId);
            stmt.setInt(2, patientId);
            stmt.setString(3, dateTime);
            stmt.setString(4, status);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean cancelAppointment(int appointmentId) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "UPDATE appointment SET Status = 'Cancelled' WHERE Appointment_ID = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, appointmentId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean rescheduleAppointment(int appointmentId, String newDateTime) {
        try (Connection conn = DatabaseManager.connectToDatabase()) {
            String sql = "UPDATE appointment SET Appointment_Time_Date = ?, Status = 'Scheduled' WHERE Appointment_ID = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newDateTime);
            stmt.setInt(2, appointmentId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean markAppointmentAsComplete(int appointmentId) {
        try (Connection conn = DatabaseManager.connectToDatabase();
                PreparedStatement stmt = conn.prepareStatement(
                        "UPDATE appointment SET status = 'Completed' WHERE appointment_id = ?")) {
            stmt.setInt(1, appointmentId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
