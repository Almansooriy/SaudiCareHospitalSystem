package doctor;

import services.AppointmentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class ShowAppointmentsPage extends JFrame {
    private final int doctorId;
    private JTable appointmentsTable;
    private DefaultTableModel appointmentsTableModel;
    private JTextField appointmentIdField;
    private JButton cancelButton, rescheduleButton, completeButton, backButton;

    // New components
    private JSpinner dateSpinner;
    private JComboBox<String> hourCombo, minuteCombo, amPmCombo;

    public ShowAppointmentsPage(int doctorId) {
        this.doctorId = doctorId;
        setTitle("Doctor Appointments");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Set background image
        setContentPane(new JLabel(new ImageIcon("./image/bg green 2.2.jpg")));
        setLayout(null);

        // Logo
        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png"));
        logoLabel.setBounds(700, 10, 300, 100);
        add(logoLabel);

        // Title
        JLabel titleLabel = new JLabel("Manage Appointments");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(350, 20, 400, 40);
        add(titleLabel);

        // Buttons
        cancelButton = new JButton("Cancel Appointment");
        cancelButton.setFont(new Font("Arial", Font.PLAIN, 16));
        cancelButton.setBounds(640, 580, 180, 35);
        add(cancelButton);

        rescheduleButton = new JButton("Reschedule Appointment");
        rescheduleButton.setFont(new Font("Arial", Font.PLAIN, 16));
        rescheduleButton.setBounds(440, 580, 190, 35);
        add(rescheduleButton);

        completeButton = new JButton("Mark as Complete");
        completeButton.setFont(new Font("Arial", Font.PLAIN, 16));
        completeButton.setBounds(230, 580, 180, 35);
        add(completeButton);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 16));
        backButton.setBounds(20, 580, 80, 35);
        add(backButton);

        // Appointment ID input
        JLabel apptIdLabel = new JLabel("Appointment ID:");
        apptIdLabel.setFont(new Font("Arial", Font.BOLD, 16));
        apptIdLabel.setBounds(30, 500, 150, 30);
        add(apptIdLabel);

        appointmentIdField = new JTextField();
        appointmentIdField.setFont(new Font("Arial", Font.PLAIN, 16));
        appointmentIdField.setBounds(180, 500, 200, 30);
        add(appointmentIdField);

        // Date & Time input section
        JLabel dateTimeLabel = new JLabel("New Date & Time:");
        dateTimeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        dateTimeLabel.setBounds(30, 540, 160, 30);
        add(dateTimeLabel);

        // Date Spinner
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dateSpinner = new JSpinner(dateModel);
        dateSpinner.setFont(new Font("Arial", Font.PLAIN, 16));
        dateSpinner.setBounds(190, 540, 150, 30);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        add(dateSpinner);

        // Hour Dropdown
        String[] hours = new String[12];
        for (int i = 0; i < 12; i++) {
            hours[i] = String.format("%02d", i + 1);
        }
        hourCombo = new JComboBox<>(hours);
        hourCombo.setFont(new Font("Arial", Font.PLAIN, 16));
        hourCombo.setBounds(350, 540, 60, 30);
        add(hourCombo);

        // Minute Dropdown
        String[] minutes = {"00", "15", "30", "45"};
        minuteCombo = new JComboBox<>(minutes);
        minuteCombo.setFont(new Font("Arial", Font.PLAIN, 16));
        minuteCombo.setBounds(420, 540, 60, 30);
        add(minuteCombo);

        // AM/PM Dropdown
        amPmCombo = new JComboBox<>(new String[]{"AM", "PM"});
        amPmCombo.setFont(new Font("Arial", Font.PLAIN, 16));
        amPmCombo.setBounds(490, 540, 70, 30);
        add(amPmCombo);

        // Table
        appointmentsTableModel = new DefaultTableModel(new String[]{"Appointment_ID", "Patient_ID", "Date_Time", "Status"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        appointmentsTable = new JTable(appointmentsTableModel);
        appointmentsTable.setFont(new Font("Arial", Font.PLAIN, 16));
        appointmentsTable.setRowHeight(24);
        appointmentsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        appointmentsTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        appointmentsTable.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(appointmentsTable);
        scrollPane.setBounds(30, 150, 920, 320);
        add(scrollPane);

        // Button actions
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cancelAppointment(e);
            }
        });

        rescheduleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                rescheduleAppointment(e);
            }
        });

        completeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                markAppointmentAsComplete(e);
            }
        });

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new DoctorHomePage(doctorId);
                dispose();
            }
        });

        showAppointments();
        setVisible(true);
    }

    private void showAppointments() {
        appointmentsTableModel.setRowCount(0); // Clear table
        List<String[]> appointments = AppointmentService.showAppointments(doctorId);
        for (String[] row : appointments) {
            appointmentsTableModel.addRow(row);
        }
    }

    private void cancelAppointment(ActionEvent e) {
        try {
            int apptId = Integer.parseInt(appointmentIdField.getText().trim());
            boolean success = AppointmentService.cancelAppointment(apptId);
            if (success) {
                JOptionPane.showMessageDialog(this, "Appointment cancelled successfully.");
                showAppointments();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to cancel appointment.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Appointment ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void rescheduleAppointment(ActionEvent e) {
        try {
            int apptId = Integer.parseInt(appointmentIdField.getText().trim());

            Date selectedDate = (Date) dateSpinner.getValue();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            String hour = (String) hourCombo.getSelectedItem();
            String minute = (String) minuteCombo.getSelectedItem();
            String ampm = (String) amPmCombo.getSelectedItem();

            int hourInt = Integer.parseInt(hour);
            if (ampm.equals("PM") && hourInt < 12) hourInt += 12;
            if (ampm.equals("AM") && hourInt == 12) hourInt = 0;

            String newDateTime = dateFormat.format(selectedDate) + String.format(" %02d:%02d:00", hourInt, Integer.parseInt(minute));

            boolean success = AppointmentService.rescheduleAppointment(apptId, newDateTime);
            if (success) {
                JOptionPane.showMessageDialog(this, "Appointment rescheduled successfully.");
                showAppointments();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to reschedule appointment.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Appointment ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void markAppointmentAsComplete(ActionEvent e) {
        try {
            int apptId = Integer.parseInt(appointmentIdField.getText().trim());
            boolean success = AppointmentService.markAppointmentAsComplete(apptId);
            if (success) {
                JOptionPane.showMessageDialog(this, "Appointment marked as complete.");
                showAppointments();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update appointment status.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Appointment ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
