package backend;

public class Appointment {
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private String appointmentDateTime;
    private String status;

    public Appointment(int appointmentId, int patientId, int doctorId, String appointmentDateTime, String status) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDateTime = appointmentDateTime;
        this.status = status;
    }

    // Getters and Setters
}
