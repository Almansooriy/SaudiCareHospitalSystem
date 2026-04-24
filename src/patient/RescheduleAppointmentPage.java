package patient;

import services.AppointmentPatientService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RescheduleAppointmentPage extends JFrame {
    private final int patientId;
    private final int appointmentId;
    private JSpinner dateSpinner;
    private JComboBox<Integer> hourComboBox;
    private JComboBox<Integer> minuteComboBox;
    private JComboBox<String> amPmComboBox;
    private JButton rescheduleButton, backButton;

    public RescheduleAppointmentPage(int patientId, int appointmentId) {
        this.patientId = patientId;
        this.appointmentId = appointmentId;

        setTitle("Reschedule Appointment");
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

        JLabel title = new JLabel("Reschedule Appointment");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.BLACK);
        title.setBounds(190, 80, 320, 30);
        background.add(title);

        JLabel dateLabel = new JLabel("Select New Date:");
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        dateLabel.setBounds(50, 140, 150, 25);
        background.add(dateLabel);

        dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setBounds(220, 140, 180, 30);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        background.add(dateSpinner);

        JLabel timeLabel = new JLabel("Select New Time:");
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        timeLabel.setBounds(50, 200, 150, 25);
        background.add(timeLabel);

        hourComboBox = new JComboBox<>();
        for (int i = 1; i <= 12; i++) hourComboBox.addItem(i);
        hourComboBox.setBounds(220, 200, 60, 30);
        hourComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        background.add(hourComboBox);

        minuteComboBox = new JComboBox<>();
        for (int i = 0; i < 60; i++) minuteComboBox.addItem(i);
        minuteComboBox.setBounds(290, 200, 60, 30);
        minuteComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        background.add(minuteComboBox);

        amPmComboBox = new JComboBox<>(new String[]{"AM", "PM"});
        amPmComboBox.setBounds(360, 200, 70, 30);
        amPmComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        background.add(amPmComboBox);

        rescheduleButton = new JButton("Reschedule");
        rescheduleButton.setFont(new Font("Arial", Font.BOLD, 16));
        rescheduleButton.setBounds(310, 280, 150, 40);
        styleButton(rescheduleButton);
        background.add(rescheduleButton);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBounds(170, 280, 100, 40);
        styleButton(backButton);
        background.add(backButton);

        // Remove lambda and use ActionListener
        rescheduleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int hour = (int) hourComboBox.getSelectedItem();
                int minute = (int) minuteComboBox.getSelectedItem();
                String amPm = (String) amPmComboBox.getSelectedItem();

                if (amPm.equals("PM") && hour != 12) hour += 12;
                if (amPm.equals("AM") && hour == 12) hour = 0;

                Date newDate = (Date) dateSpinner.getValue();
                newDate.setHours(hour);
                newDate.setMinutes(minute);
                newDate.setSeconds(0);

                String newDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(newDate);
                boolean success = new AppointmentPatientService().rescheduleAppointment(appointmentId, newDateTime);

                if (success) {
                    JOptionPane.showMessageDialog(RescheduleAppointmentPage.this, "Appointment rescheduled successfully!");
                    new ViewAppointmentsPage(patientId).setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(RescheduleAppointmentPage.this, "Failed to reschedule the appointment.");
                }
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewAppointmentsPage(patientId).setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(0, 150, 136));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}
