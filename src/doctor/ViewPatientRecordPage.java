package doctor;

import services.DoctorService;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class ViewPatientRecordPage extends JFrame {

    private JTextField idSearchField;
    private JTextField idField, fnameField, lnameField, genderField, dobField, ageField;
    private JTextArea medicalHistoryArea, familyHistoryArea, diagnosisArea, currentMedicineArea;

    private int currentPatientId = -1;
    private int doctorId;

    public ViewPatientRecordPage(int doctorId) {
        this.doctorId = doctorId;

        setTitle("View Patient Record");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setContentPane(new JLabel(new ImageIcon("./image/bg green 2.2.jpg"))); // Background image
        setLayout(null);

        // Logo
        JLabel logo = new JLabel(new ImageIcon("./image/logo.png"));
        logo.setBounds(350, 10, 200, 60);
        add(logo);

        JLabel subtitle = new JLabel("YOUR HEALTH, OUR EXPERTISE", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setBounds(300, 70, 300, 20);
        add(subtitle);

        // Search
        JLabel searchLabel = new JLabel("Search Patient by ID:");
        searchLabel.setBounds(50, 100, 200, 25);
        searchLabel.setForeground(Color.BLACK);
        add(searchLabel);

        idSearchField = new JTextField();
        idSearchField.setBounds(220, 100, 100, 25);
        add(idSearchField);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(330, 100, 100, 25);
        add(searchBtn);

        // Patient ID
        JLabel idLabel = new JLabel("Patient ID:");
        idLabel.setBounds(50, 140, 100, 25);
        idLabel.setForeground(Color.BLACK);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(150, 140, 100, 25);
        idField.setEditable(false);
        add(idField);

        // First Name
        JLabel fnameLabel = new JLabel("First Name:");
        fnameLabel.setBounds(280, 140, 100, 25);
        fnameLabel.setForeground(Color.BLACK);
        add(fnameLabel);

        fnameField = new JTextField();
        fnameField.setBounds(380, 140, 100, 25);
        fnameField.setEditable(false);
        add(fnameField);

        // Last Name
        JLabel lnameLabel = new JLabel("Last Name:");
        lnameLabel.setBounds(500, 140, 100, 25);
        lnameLabel.setForeground(Color.BLACK);
        add(lnameLabel);

        lnameField = new JTextField();
        lnameField.setBounds(600, 140, 100, 25);
        lnameField.setEditable(false);
        add(lnameField);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 180, 100, 25);
        genderLabel.setForeground(Color.BLACK);
        add(genderLabel);

        genderField = new JTextField();
        genderField.setBounds(150, 180, 100, 25);
        genderField.setEditable(false);
        add(genderField);

        // DOB
        JLabel dobLabel = new JLabel("Date of Birth:");
        dobLabel.setBounds(280, 180, 100, 25);
        dobLabel.setForeground(Color.BLACK);
        add(dobLabel);

        dobField = new JTextField();
        dobField.setBounds(380, 180, 100, 25);
        dobField.setEditable(false);
        add(dobField);

        // Age
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(500, 180, 50, 25);
        ageLabel.setForeground(Color.BLACK);
        add(ageLabel);

        ageField = new JTextField();
        ageField.setBounds(550, 180, 50, 25);
        ageField.setEditable(false);
        add(ageField);

        // Medical Info
        JLabel medicalLabel = new JLabel("Medical History:");
        medicalLabel.setBounds(50, 220, 200, 20);
        medicalLabel.setForeground(Color.BLACK);
        add(medicalLabel);

        medicalHistoryArea = new JTextArea();
        medicalHistoryArea.setEditable(false);
        JScrollPane medicalScroll = new JScrollPane(medicalHistoryArea);
        medicalScroll.setBounds(50, 240, 300, 100);
        add(medicalScroll);

        JLabel familyLabel = new JLabel("Family Medical History:");
        familyLabel.setBounds(400, 220, 200, 20);
        familyLabel.setForeground(Color.BLACK);
        add(familyLabel);

        familyHistoryArea = new JTextArea();
        familyHistoryArea.setEditable(false);
        JScrollPane familyScroll = new JScrollPane(familyHistoryArea);
        familyScroll.setBounds(400, 240, 300, 100);
        add(familyScroll);

        JLabel diagnosisLabel = new JLabel("Diagnosis:");
        diagnosisLabel.setBounds(50, 350, 200, 20);
        diagnosisLabel.setForeground(Color.BLACK);
        add(diagnosisLabel);

        diagnosisArea = new JTextArea();
        JScrollPane diagnosisScroll = new JScrollPane(diagnosisArea);
        diagnosisScroll.setBounds(50, 370, 300, 100);
        add(diagnosisScroll);

        JLabel medicineLabel = new JLabel("Current Medicine:");
        medicineLabel.setBounds(400, 350, 200, 20);
        medicineLabel.setForeground(Color.BLACK);
        add(medicineLabel);

        currentMedicineArea = new JTextArea();
        JScrollPane medicineScroll = new JScrollPane(currentMedicineArea);
        medicineScroll.setBounds(400, 370, 300, 100);
        add(medicineScroll);

        // Buttons
        JButton saveBtn = new JButton("Save all changes");
        saveBtn.setBounds(350, 490, 200, 30);
        add(saveBtn);

        JButton prescriptionBtn = new JButton("Add Prescription");
        prescriptionBtn.setBounds(350, 530, 200, 30);
        add(prescriptionBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(50, 600, 100, 30);
        add(backBtn);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(720, 600, 100, 30);
        add(exitBtn);

        // Listeners
        searchBtn.addActionListener(e -> searchPatient());
        saveBtn.addActionListener(e -> savePatientRecord());
        prescriptionBtn.addActionListener(e -> openPrescriptionPage());
        exitBtn.addActionListener(e -> dispose());
        backBtn.addActionListener(e -> {
            new DoctorHomePage(doctorId);
            dispose();
        });

        setVisible(true);
    }

    private void searchPatient() {
        String idText = idSearchField.getText().trim();

        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the Patient ID.");
            return;
        }

        try {
            int id = Integer.parseInt(idText);

            Map<String, Object> record = DoctorService.getFullPatientRecord(id);
            if (record == null || record.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No records found for this patient.");
                return;
            }

            currentPatientId = id;
            idField.setText(String.valueOf(id));
            fnameField.setText(String.valueOf(record.get("Fname")));
            lnameField.setText(String.valueOf(record.get("Lname")));
            genderField.setText(String.valueOf(record.get("Gender")));
            dobField.setText(String.valueOf(record.get("DOB")));

            String dobStr = String.valueOf(record.get("DOB"));
            int age = calculateAge(dobStr);
            ageField.setText(String.valueOf(age));

            medicalHistoryArea.setText(String.valueOf(record.get("Medical_History")));
            familyHistoryArea.setText(String.valueOf(record.get("Family_History")));
            diagnosisArea.setText(String.valueOf(record.get("Diagnosis")));
            currentMedicineArea.setText(String.valueOf(record.get("Current_Medicine")));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format. Please enter a number.");
        }
    }

    private void savePatientRecord() {
        if (currentPatientId == -1) {
            JOptionPane.showMessageDialog(this, "Please search and select a patient first.");
            return;
        }

        String medical = medicalHistoryArea.getText();
        String family = familyHistoryArea.getText();
        String diagnosis = diagnosisArea.getText();
        String medicine = currentMedicineArea.getText();

        boolean success = DoctorService.updatePatientRecord(currentPatientId, medical, family, diagnosis, medicine);
        if (success) {
            JOptionPane.showMessageDialog(this, "Patient record updated successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update patient record.");
        }
    }

    private void openPrescriptionPage() {
        if (currentPatientId == -1) {
            JOptionPane.showMessageDialog(this, "Please search for and select a patient first.");
            return;
        }
        Integer appointmentId = DoctorService.getLatestAppointmentId(doctorId, currentPatientId);
        if (appointmentId == null) {
            JOptionPane.showMessageDialog(this, "No appointment found for this doctor-patient pair.");
            return;
        }

        new AddPrescriptionPage(doctorId, currentPatientId, appointmentId);
        dispose();
    }

    private int calculateAge(String dob) {
        try {
            String[] parts = dob.split("-");
            int birthYear = Integer.parseInt(parts[0]);
            int currentYear = java.time.LocalDate.now().getYear();
            return currentYear - birthYear;
        } catch (Exception e) {
            return 0;
        }
    }
}
