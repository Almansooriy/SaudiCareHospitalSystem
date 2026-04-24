package doctor;

import services.DoctorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class viewPatientPage extends JFrame {
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private JButton viewButton, backButton;
    private int doctorId; // ✅ Add this line

    public viewPatientPage(int doctorId) {
        this.doctorId = doctorId; // ✅ Store doctorId for later use

        setTitle("View All Patients");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setContentPane(new JLabel(new ImageIcon("./image/bg green 2.2.jpg")));
        setLayout(null);

        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png"));
        logoLabel.setBounds(700, 10, 300, 100);
        add(logoLabel);

        JLabel titleLabel = new JLabel("All Patients");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(350, 20, 400, 40);
        add(titleLabel);

        viewButton = new JButton("Show All Patients");
        viewButton.setFont(new Font("Arial", Font.PLAIN, 16));
        viewButton.setBounds(400, 100, 180, 35);
        add(viewButton);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 16));
        backButton.setBounds(20, 100, 80, 35);
        add(backButton);

        String[] columns = {
            "Patient ID", "First Name", "Last Name", "Gender", "DOB", "Phone",
            "Email", "Insurance", "Insurance ID", "Username"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        patientTable = new JTable(tableModel);
        patientTable.setFont(new Font("Arial", Font.PLAIN, 16));
        patientTable.setRowHeight(24);
        patientTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        patientTable.setAutoCreateRowSorter(true);
        patientTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(patientTable);
        scrollPane.setBounds(30, 160, 920, 380);
        add(scrollPane);

        // Replacing lambda with anonymous classes
        viewButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                loadPatientData();
            }
        });

        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new DoctorHomePage(doctorId).setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }

    private void loadPatientData() {
        tableModel.setRowCount(0);
        List<Map<String, Object>> patients = DoctorService.getAllPatientsWithAppointments(doctorId);
        for (Map<String, Object> patient : patients) {
            tableModel.addRow(new Object[]{
                patient.get("Patient_ID"),
                patient.get("Fname"),
                patient.get("Lname"),
                patient.get("Gender"),
                patient.get("DOB"),
                patient.get("Phone_no"),
                patient.get("Email"),
                patient.get("Insurance"),
                patient.get("Insurance_ID"),
                patient.get("Username")
            });
        }
    }
}
