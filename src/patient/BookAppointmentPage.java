package patient;

import backend.Patient;
import services.PatientService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class BookAppointmentPage extends JFrame {
    private JComboBox<Integer> hourComboBox;
    private JComboBox<Integer> minuteComboBox;
    private JComboBox<String> amPmComboBox;
    private JComboBox<String> doctorComboBox;
    private JSpinner dateSpinner;
    private JButton bookButton, backButton;
    private Map<Integer, String> doctorMap;

    public BookAppointmentPage(int patientId) {
        setTitle("Book Appointment");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setResizable(false); // Prevent resizing
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel background = new JLabel(new ImageIcon("./image/bg green 2.2.jpg"));
        background.setBounds(0, 0, 700, 550);
        add(background);

        JLabel logo = new JLabel(new ImageIcon("./image/logo.png"));
        logo.setBounds(230, 10, 120, 60);
        background.add(logo);

        JLabel bookTitle = new JLabel("Book Appointment");
        bookTitle.setFont(new Font("Arial", Font.BOLD, 22));
        bookTitle.setBounds(220, 80, 250, 30);
        background.add(bookTitle);

        JLabel dateLabel = new JLabel("Choose Date:");
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        dateLabel.setBounds(50, 130, 150, 25);
        background.add(dateLabel);

        dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setBounds(200, 130, 180, 30);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        background.add(dateSpinner);

        JLabel timeLabel = new JLabel("Choose Time:");
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        timeLabel.setBounds(50, 180, 150, 25);
        background.add(timeLabel);

        hourComboBox = new JComboBox<>();
        for (int i = 1; i <= 12; i++) hourComboBox.addItem(i);
        hourComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        hourComboBox.setBounds(200, 180, 60, 30);
        background.add(hourComboBox);

        minuteComboBox = new JComboBox<>();
        for (int i = 0; i < 60; i++) minuteComboBox.addItem(i);
        minuteComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        minuteComboBox.setBounds(270, 180, 60, 30);
        background.add(minuteComboBox);

        amPmComboBox = new JComboBox<>(new String[]{"AM", "PM"});
        amPmComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        amPmComboBox.setBounds(340, 180, 70, 30);
        background.add(amPmComboBox);

        JLabel doctorLabel = new JLabel("Choose Doctor:");
        doctorLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        doctorLabel.setBounds(50, 230, 150, 25);
        background.add(doctorLabel);

        doctorComboBox = new JComboBox<>();
        doctorComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        doctorComboBox.setBounds(200, 230, 250, 30);
        background.add(doctorComboBox);

        bookButton = new JButton("Book");
        bookButton.setFont(new Font("Arial", Font.BOLD, 16));
        bookButton.setBounds(310, 300, 100, 35);
        background.add(bookButton);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBounds(190, 300, 100, 35);
        background.add(backButton);

        doctorMap = PatientService.getAllDoctors();
        for (Map.Entry<Integer, String> entry : doctorMap.entrySet()) {
            doctorComboBox.addItem(entry.getValue());
        }

        // Replacing lambda expression with a regular ActionListener
        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int hour = (int) hourComboBox.getSelectedItem();
                int minute = (int) minuteComboBox.getSelectedItem();
                String ampm = (String) amPmComboBox.getSelectedItem();

                if (ampm.equals("PM") && hour != 12) hour += 12;
                if (ampm.equals("AM") && hour == 12) hour = 0;

                Date date = (Date) dateSpinner.getValue();
                date.setHours(hour);
                date.setMinutes(minute);
                date.setSeconds(0);

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String formattedDateTime = sdf.format(date);

                String selectedDoctorName = (String) doctorComboBox.getSelectedItem();
                int selectedDoctorId = -1;
                for (Map.Entry<Integer, String> entry : doctorMap.entrySet()) {
                    if (entry.getValue().equals(selectedDoctorName)) {
                        selectedDoctorId = entry.getKey();
                        break;
                    }
                }

                boolean success = PatientService.bookAppointment(patientId, selectedDoctorId, formattedDateTime);
                if (success) {
                    JOptionPane.showMessageDialog(null, "Appointment Booked Successfully!");
                    new PatientHomePage(patientId).setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to book appointment.");
                }
            }
        });

        // Replacing lambda expression with a regular ActionListener
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new PatientHomePage(patientId).setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }
}
