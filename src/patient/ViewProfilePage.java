package patient;

import backend.Patient;
import services.PatientService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;

public class ViewProfilePage extends JFrame {

    public ViewProfilePage(int patientId) {
        setTitle("Patient Profile");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // Fetch Patient details
        Patient patient = PatientService.fetchPatientById(patientId);

        // Background panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon backgroundIcon = new ImageIcon("./image/bg green 2.2.jpg");
                g.drawImage(backgroundIcon.getImage(), 0, 0, getWidth(), getHeight(), null);
            }
        };
        backgroundPanel.setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Patient Profile", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 102, 0));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        backgroundPanel.add(titleLabel, BorderLayout.NORTH);

        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setOpaque(false);
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        if (patient != null) {
            addInfoRow(infoPanel, "Patient ID:", String.valueOf(patient.getPatientId()));
            addInfoRow(infoPanel, "First Name:", patient.getFname());
            addInfoRow(infoPanel, "Last Name:", patient.getLname());
            addInfoRow(infoPanel, "Gender:", patient.getGender());

            // Format the Date of Birth
            if (patient.getDob() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // You can change the format as needed
                addInfoRow(infoPanel, "Date of Birth:", sdf.format(patient.getDob()));
            } else {
                addInfoRow(infoPanel, "Date of Birth:", "N/A");
            }

            addInfoRow(infoPanel, "Phone Number:", patient.getPhoneNo());
            addInfoRow(infoPanel, "Email:", patient.getEmail());
            addInfoRow(infoPanel, "Insurance:", patient.getInsurance());
            addInfoRow(infoPanel, "Insurance ID:", patient.getInsuranceId());
        } else {
            JLabel notFoundLabel = new JLabel("Patient not found.", SwingConstants.CENTER);
            notFoundLabel.setFont(new Font("Arial", Font.BOLD, 20));
            notFoundLabel.setForeground(Color.RED);
            infoPanel.add(notFoundLabel);
        }

        JScrollPane scrollPane = new JScrollPane(infoPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        backgroundPanel.add(scrollPane, BorderLayout.CENTER);

        // Back button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        JButton backButton = new JButton("Back");
        backButton.setPreferredSize(new Dimension(120, 40));
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(Color.BLACK);
        backButton.setFocusPainted(false);
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        buttonPanel.add(backButton);
        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Navigate to the previous page or home page
                new PatientHomePage(patientId).setVisible(true);
                dispose();
            }
        });

        setContentPane(backgroundPanel);
        setVisible(true);
    }

    private void addInfoRow(JPanel panel, String field, String value) {
        JPanel rowPanel = new JPanel(new BorderLayout());
        rowPanel.setOpaque(false);
        rowPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        JLabel fieldLabel = new JLabel(field);
        fieldLabel.setFont(new Font("Arial", Font.BOLD, 18));
        fieldLabel.setForeground(new Color(0, 102, 0));
        rowPanel.add(fieldLabel, BorderLayout.WEST);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        valueLabel.setForeground(Color.BLACK);
        rowPanel.add(valueLabel, BorderLayout.EAST);

        panel.add(rowPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
    }
}
