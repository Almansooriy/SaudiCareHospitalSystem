package patient;

import services.AppointmentPatientService;
import services.AppointmentPatientService.Appointment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ViewAppointmentsPage extends JFrame {

    private final int patientId;
    private AppointmentPatientService service;
    private JTable appointmentTable;
    private DefaultTableModel tableModel;

    public ViewAppointmentsPage(int patientId) {
        this.patientId = patientId;
        this.service = new AppointmentPatientService();

        setTitle("My Appointments");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel background = new JLabel(new ImageIcon("./image/bg green 2.2.jpg"));
        background.setBounds(0, 0, 700, 550);
        add(background);

        JLabel logo = new JLabel(new ImageIcon("./image/logo.png"));
        logo.setBounds(230, 10, 250, 70);
        background.add(logo);

        JLabel title = new JLabel("My Appointments");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.BLACK);
        title.setBounds(220, 80, 250, 30);
        background.add(title);

        String[] columns = {"Appointment ID", "Date & Time", "Doctor", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false; // make table read-only
            }
        };

        appointmentTable = new JTable(tableModel);
        appointmentTable.setFont(new Font("Arial", Font.PLAIN, 14));
        appointmentTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(appointmentTable);
        scrollPane.setBounds(50, 130, 600, 200);
        background.add(scrollPane);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setBounds(50, 350, 600, 50);
        buttonPanel.setOpaque(false);
        background.add(buttonPanel);

        JButton rescheduleButton = new JButton("Reschedule");
        JButton cancelButton = new JButton("Cancel");
        JButton backButton = new JButton("Back");

        styleButton(rescheduleButton);
        styleButton(cancelButton);
        styleButton(backButton);

        buttonPanel.add(rescheduleButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(backButton);

        loadAppointments();

        // Reschedule button action
        rescheduleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = appointmentTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(ViewAppointmentsPage.this, "Please select an appointment to reschedule.");
                    return;
                }

                Object appointmentIdObject = tableModel.getValueAt(selectedRow, 0);
                int appointmentId = -1;

                if (appointmentIdObject instanceof String) {
                    try {
                        appointmentId = Integer.parseInt((String) appointmentIdObject);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(ViewAppointmentsPage.this, "Invalid appointment ID format.");
                        return;  // Exit if invalid format
                    }
                } else if (appointmentIdObject instanceof Integer) {
                    appointmentId = (Integer) appointmentIdObject;
                }

                new RescheduleAppointmentPage(patientId, appointmentId).setVisible(true);
                dispose();
            }
        });

        // Cancel button action
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = appointmentTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(ViewAppointmentsPage.this, "Please select an appointment to cancel.");
                    return;
                }

                Object appointmentIdObject = tableModel.getValueAt(selectedRow, 0);
                int appointmentId = -1;

                if (appointmentIdObject instanceof String) {
                    try {
                        appointmentId = Integer.parseInt((String) appointmentIdObject);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(ViewAppointmentsPage.this, "Invalid appointment ID format.");
                        return;
                    }
                } else if (appointmentIdObject instanceof Integer) {
                    appointmentId = (Integer) appointmentIdObject;
                }

                int confirm = JOptionPane.showConfirmDialog(ViewAppointmentsPage.this, "Are you sure you want to cancel this appointment?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    boolean success = service.cancelAppointment(appointmentId);
                    if (success) {
                        JOptionPane.showMessageDialog(ViewAppointmentsPage.this, "Appointment canceled successfully.");
                        loadAppointments();
                    } else {
                        JOptionPane.showMessageDialog(ViewAppointmentsPage.this, "Failed to cancel appointment.");
                    }
                }
            }
        });

        // Back button action
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new PatientHomePage(patientId).setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }

    // Load the list of appointments for the patient
    private void loadAppointments() {
        tableModel.setRowCount(0); // clear table
        List<Appointment> appointments = service.getAppointmentsForPatient(patientId);

        if (appointments.isEmpty()) {
            tableModel.addRow(new Object[]{"No Appointments", "", "", ""});
        } else {
            for (Appointment appt : appointments) {
                tableModel.addRow(new Object[]{appt.id, appt.time, appt.doctorName, appt.status});
            }
        }
    }

    // Style buttons
    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(0, 150, 136));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}
