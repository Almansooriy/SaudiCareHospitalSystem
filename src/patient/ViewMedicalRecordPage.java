package patient;

import backend.Prescription;
import services.MedicalRecordService;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

public class ViewMedicalRecordPage extends JFrame {

    private JTextArea medicalHistoryArea, familyHistoryArea, diagnosisArea, currentMedicineArea;
    private JList<String> prescriptionList;
    private DefaultListModel<String> prescriptionListModel;

    private final int patientId;
    private final MedicalRecordService service;

    public ViewMedicalRecordPage(int patientId) {
        this.patientId = patientId;
        this.service = new MedicalRecordService();

        setTitle("My Medical Record");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new JLabel(new ImageIcon("./image/bg green 2.2.jpg")));
        setLayout(null);

        // Logo
        JLabel logo = new JLabel(new ImageIcon("./image/logo.png"));
        logo.setBounds(350, 10, 200, 60);
        add(logo);

        JLabel subtitle = new JLabel("MY MEDICAL RECORD", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.BOLD, 20));
        subtitle.setBounds(300, 70, 300, 25);
        add(subtitle);

        // Medical Info
        JLabel medicalLabel = new JLabel("Medical History:");
        medicalLabel.setBounds(50, 120, 200, 20);
        add(medicalLabel);

        medicalHistoryArea = new JTextArea();
        medicalHistoryArea.setEditable(false); // Make uneditable
        JScrollPane medicalScroll = new JScrollPane(medicalHistoryArea);
        medicalScroll.setBounds(50, 140, 300, 80);
        add(medicalScroll);

        JLabel familyLabel = new JLabel("Family Medical History:");
        familyLabel.setBounds(400, 120, 200, 20);
        add(familyLabel);

        familyHistoryArea = new JTextArea();
        familyHistoryArea.setEditable(false); // Make uneditable
        JScrollPane familyScroll = new JScrollPane(familyHistoryArea);
        familyScroll.setBounds(400, 140, 300, 80);
        add(familyScroll);

        JLabel diagnosisLabel = new JLabel("Diagnosis:");
        diagnosisLabel.setBounds(50, 230, 200, 20);
        add(diagnosisLabel);

        diagnosisArea = new JTextArea();
        diagnosisArea.setEditable(false); // Make uneditable
        JScrollPane diagnosisScroll = new JScrollPane(diagnosisArea);
        diagnosisScroll.setBounds(50, 250, 300, 80);
        add(diagnosisScroll);

        JLabel medicineLabel = new JLabel("Current Medicine:");
        medicineLabel.setBounds(400, 230, 200, 20);
        add(medicineLabel);

        currentMedicineArea = new JTextArea();
        currentMedicineArea.setEditable(false); // Make uneditable
        JScrollPane medicineScroll = new JScrollPane(currentMedicineArea);
        medicineScroll.setBounds(400, 250, 300, 80);
        add(medicineScroll);

        // Prescription History
        JLabel presLabel = new JLabel("Prescription History:");
        presLabel.setBounds(50, 350, 200, 25);
        add(presLabel);

        prescriptionListModel = new DefaultListModel<>();
        prescriptionList = new JList<>(prescriptionListModel);
        JScrollPane presScroll = new JScrollPane(prescriptionList);
        presScroll.setBounds(50, 380, 700, 150);
        add(presScroll);

        // Buttons
        JButton saveBtn = new JButton("Save Changes");
        saveBtn.setBounds(200, 550, 150, 30);
        add(saveBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(370, 550, 100, 30);
        add(backBtn);

        JButton printBtn = new JButton("Print to File");
        printBtn.setBounds(490, 550, 150, 30);
        add(printBtn);

        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                saveRecord();
            }
        });
        
        backBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new PatientHomePage(patientId).setVisible(true);
                dispose();
            }
        });
        
        printBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                printPrescriptionToFile();
            }
        });

        loadMedicalRecord();
        loadPrescriptionHistory();

        setVisible(true);
    }

    private void loadMedicalRecord() {
        Map<String, Object> record = service.getPatientRecord(patientId);
        
        
        medicalHistoryArea.setText(String.valueOf(record.getOrDefault("Medical_History", "null")));
        familyHistoryArea.setText(String.valueOf(record.getOrDefault("Family_History", "null")));
        diagnosisArea.setText(String.valueOf(record.getOrDefault("Diagnosis", "null")));
        currentMedicineArea.setText(String.valueOf(record.getOrDefault("Current_Medicine", "null")));
    }

    private void loadPrescriptionHistory() {
        prescriptionListModel.clear();
        List<Prescription> prescriptions = service.getPrescriptionsForPatient(patientId);

        if (prescriptions.isEmpty()) {
            prescriptionListModel.addElement("No prescriptions found.");
        } else {
            StringBuilder htmlTable = new StringBuilder("<html><body><table border='1' cellpadding='5' cellspacing='0'>");
            // Header row
            htmlTable.append("<tr>")
                    .append("<th>Medicine</th>")
                    .append("<th>Dosage</th>")
                    .append("<th>Quantity</th>")
                    .append("<th>Issue Date</th>")
                    .append("<th>Price ($)</th>")
                    .append("<th>Doctor</th>")
                    .append("</tr>");

            // Data rows
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
            for (Prescription p : prescriptions) {
                htmlTable.append("<tr>")
                        .append("<td>").append(p.getMedicineName()).append("</td>")
                        .append("<td>").append(p.getDosage()).append("</td>")
                        .append("<td>").append(p.getQuantity()).append("</td>")
                        .append("<td>").append(p.getIssueDate() != null ? dateFormat.format(p.getIssueDate()) : "N/A").append("</td>")
                        .append("<td>").append(String.format("%.2f", p.getMedicationPrice())).append("</td>")
                        .append("<td>").append(p.getDoctorName() != null ? p.getDoctorName() : "N/A").append("</td>")
                        .append("</tr>");
            }

            htmlTable.append("</table></body></html>");

            // Add full table as single string item
            prescriptionListModel.addElement(htmlTable.toString());
        }
    }

    private void printPrescriptionToFile() {
        List<Prescription> prescriptions = service.getPrescriptionsForPatient(patientId);

        if (prescriptions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No prescriptions to print.");
            return;
        }

        StringBuilder fileContent = new StringBuilder();
        fileContent.append("Prescription History\n\n");
        fileContent.append(String.format("%-20s %-10s %-10s %-15s %-10s %-20s\n",
                "Medicine", "Dosage", "Quantity", "Issue Date", "Price ($)", "Doctor"));
        fileContent.append("---------------------------------------------------------------------------------------------\n");

        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        for (Prescription p : prescriptions) {
            fileContent.append(String.format("%-20s %-10s %-10d %-15s $%-9.2f %-20s\n",
                    p.getMedicineName(),
                    p.getDosage(),
                    p.getQuantity(),
                    p.getIssueDate() != null ? dateFormat.format(p.getIssueDate()) : "N/A",
                    p.getMedicationPrice(),
                    p.getDoctorName() != null ? p.getDoctorName() : "N/A"));
        }

        try {
            java.nio.file.Files.write(java.nio.file.Paths.get("prescription_history.txt"), fileContent.toString().getBytes());
            JOptionPane.showMessageDialog(this, "Prescription history saved to 'prescription_history.txt'.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error writing to file: " + ex.getMessage());
        }
    }

    private void saveRecord() {
        String med = medicalHistoryArea.getText();
        String fam = familyHistoryArea.getText();
        String diag = diagnosisArea.getText();
        String curr = currentMedicineArea.getText();

        boolean updated = service.updatePatientRecord(patientId, med, fam, diag, curr);
        JOptionPane.showMessageDialog(this, updated ? "Record updated." : "Failed to update.");
    }
}
