package backend;

import java.util.ArrayList;

public class PatientRecord {
    private ArrayList<String> medicalHistory;
    private ArrayList<String> familyHistory;
    private ArrayList<String> currentMedicine;
    private ArrayList<String> diagnosisHistory;

    public PatientRecord() {
        this.medicalHistory = new ArrayList<>();
        this.familyHistory = new ArrayList<>();
        this.currentMedicine = new ArrayList<>();
        this.diagnosisHistory = new ArrayList<>();
    }

    // Add methods to add data
    public void addMedicalHistory(String record) {
        medicalHistory.add(record);
    }

    public void addFamilyHistory(String record) {
        familyHistory.add(record);
    }

    public void addCurrentMedicine(String medicine) {
        currentMedicine.add(medicine);
    }

    public void addDiagnosisHistory(String diagnosis) {
        diagnosisHistory.add(diagnosis);
    }

    // Getters
    public ArrayList<String> getMedicalHistory() { return medicalHistory; }
    public ArrayList<String> getFamilyHistory() { return familyHistory; }
    public ArrayList<String> getCurrentMedicine() { return currentMedicine; }
    public ArrayList<String> getDiagnosisHistory() { return diagnosisHistory; }
}
