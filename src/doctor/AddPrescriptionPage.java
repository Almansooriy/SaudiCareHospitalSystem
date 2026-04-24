package doctor;

import services.PrescriptionService;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import java.time.LocalDate;

public class AddPrescriptionPage extends JFrame {

    private JTextField txtPrescriptionId, txtAppointmentId, txtDosage, txtQuantity, txtIssueDate, txtMedicationPrice;
    private JComboBox<String> comboMedicineName;
    private JButton btnAddPrescription, btnBack, btnExit;
    private int doctorId, patientId, appointmentId;

    public AddPrescriptionPage(int doctorId, int patientId, int appointmentId) {
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.appointmentId = appointmentId;

        setTitle("Add new prescription");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Background panel
        JLabel background = new JLabel(new ImageIcon("./image/bg green 2.2.jpg"));
        background.setLayout(null);
        setContentPane(background);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JLabel lblPrescriptionId = new JLabel("Prescription ID:");
        JLabel lblAppointmentId = new JLabel("Appointment ID:");
        JLabel lblMedicineName = new JLabel("Medicine name:");
        JLabel lblDosage = new JLabel("Dosage:");
        JLabel lblQuantity = new JLabel("Quantity:");
        JLabel lblIssueDate = new JLabel("Issue date:");
        JLabel lblMedicationPrice = new JLabel("Medication price:");

        txtPrescriptionId = new JTextField();
        txtPrescriptionId.setEditable(false);

        txtAppointmentId = new JTextField(String.valueOf(appointmentId));
        txtAppointmentId.setEditable(false);

        comboMedicineName = new JComboBox<>();
        for (String med : PrescriptionService.getAllMedicationNames()) {
            comboMedicineName.addItem(med);
        }

        txtDosage = new JTextField();
        txtQuantity = new JTextField();
        txtIssueDate = new JTextField(Date.valueOf(LocalDate.now()).toString());
        txtMedicationPrice = new JTextField();
        txtMedicationPrice.setEditable(false);

        btnAddPrescription = new JButton("Add prescription");
        btnBack = new JButton("Back");
        btnExit = new JButton("Exit");

        int leftX = 200, rightX = 500, y = 50, spacing = 50, fieldWidth = 150, fieldHeight = 25;

        lblPrescriptionId.setBounds(leftX, y, 120, 25);
        txtPrescriptionId.setBounds(leftX + 130, y, fieldWidth, fieldHeight);

        lblIssueDate.setBounds(rightX, y, 120, 25);
        txtIssueDate.setBounds(rightX + 130, y, fieldWidth, fieldHeight);

        y += spacing;
        lblAppointmentId.setBounds(leftX, y, 120, 25);
        txtAppointmentId.setBounds(leftX + 130, y, fieldWidth, fieldHeight);

        y += spacing;
        lblMedicineName.setBounds(leftX, y, 120, 25);
        comboMedicineName.setBounds(leftX + 130, y, fieldWidth, fieldHeight);

        lblMedicationPrice.setBounds(rightX, y, 120, 25);
        txtMedicationPrice.setBounds(rightX + 130, y, fieldWidth, fieldHeight);

        y += spacing;
        lblDosage.setBounds(leftX, y, 120, 25);
        txtDosage.setBounds(leftX + 130, y, fieldWidth, fieldHeight);

        y += spacing;
        lblQuantity.setBounds(leftX, y, 120, 25);
        txtQuantity.setBounds(leftX + 130, y, fieldWidth, fieldHeight);

        btnAddPrescription.setBounds(340, y + 60, 150, 30);
        btnBack.setBounds(150, y + 100, 80, 30);
        btnExit.setBounds(580, y + 100, 80, 30);

        addComponentsToPane(getContentPane(),
                lblPrescriptionId, txtPrescriptionId,
                lblAppointmentId, txtAppointmentId,
                lblMedicineName, comboMedicineName,
                lblDosage, txtDosage,
                lblQuantity, txtQuantity,
                lblIssueDate, txtIssueDate,
                lblMedicationPrice, txtMedicationPrice,
                btnAddPrescription, btnBack, btnExit
        );

        int nextId = PrescriptionService.getNextPrescriptionId();
        txtPrescriptionId.setText(String.valueOf(nextId));

        comboMedicineName.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updatePrice();
            }
        });

        txtQuantity.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updatePrice(); }
            public void removeUpdate(DocumentEvent e) { updatePrice(); }
            public void changedUpdate(DocumentEvent e) { updatePrice(); }
        });

        btnAddPrescription.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addPrescription();
            }
        });

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ViewPatientRecordPage(doctorId);
                dispose();
            }
        });

        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void updatePrice() {
        String selectedMedicine = (String) comboMedicineName.getSelectedItem();
        if (selectedMedicine == null) return;

        try {
            int quantity = Integer.parseInt(txtQuantity.getText());
            double price = PrescriptionService.getMedicationPrice(selectedMedicine, quantity);
            txtMedicationPrice.setText(String.valueOf(price));
        } catch (NumberFormatException ex) {
            txtMedicationPrice.setText("0.0");
        }
    }

    private void addComponentsToPane(Container pane, JComponent... components) {
        for (JComponent comp : components) {
            pane.add(comp);
        }
    }

    private void addPrescription() {
        try {
            int prescriptionId = Integer.parseInt(txtPrescriptionId.getText());
            String medicineName = (String) comboMedicineName.getSelectedItem();
            String dosage = txtDosage.getText();
            int quantity = Integer.parseInt(txtQuantity.getText());
            Date issueDate = Date.valueOf(txtIssueDate.getText());
            double price = Double.parseDouble(txtMedicationPrice.getText());

            if (medicineName == null || dosage.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.");
                return;
            }

            boolean success = PrescriptionService.addPrescription(
                    prescriptionId, medicineName, dosage, quantity, issueDate, price, doctorId, patientId, appointmentId
            );

            if (success) {
                JOptionPane.showMessageDialog(this, "Prescription added successfully!");
                new ViewPatientRecordPage(doctorId);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error adding prescription.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input or database error.");
            ex.printStackTrace();
        }
    }
}
