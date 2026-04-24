package backend;

import java.math.BigDecimal;
import java.util.Date;

public class Prescription {

    private int prescriptionId;
    private String medicineName;
    private int quantity;
    private String dosage;
    private Date issueDate;
    private BigDecimal medicationPrice;

    public Prescription() {
        // Default constructor
    }

    public Prescription(String medicineName, int quantity, String dosage, Date issueDate, BigDecimal medicationPrice) {
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.dosage = dosage;
        this.issueDate = issueDate;
        this.medicationPrice = medicationPrice;
    }

    // Getters and setters
    public int getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(int prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public BigDecimal getMedicationPrice() {
        return medicationPrice;
    }

    public void setMedicationPrice(BigDecimal medicationPrice) {
        this.medicationPrice = medicationPrice;
    }

    private String doctorName;

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

}
