package doctor;

import backend.Doctor;
import services.DoctorService;

import javax.swing.*;
import java.awt.*;

public class ViewDoctorProfilePage extends JFrame {

    public ViewDoctorProfilePage(int doctorId) {
        setTitle("Doctor Profile");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // Fetch doctor details
        Doctor doctor = DoctorService.fetchDoctorById(doctorId);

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
        JLabel titleLabel = new JLabel("Doctor Profile", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 102, 0));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        backgroundPanel.add(titleLabel, BorderLayout.NORTH);

        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setOpaque(false);
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        if (doctor != null) {
            addInfoRow(infoPanel, "Doctor ID:", String.valueOf(doctor.getDoctorId()));
            addInfoRow(infoPanel, "First Name:", doctor.getFName());
            addInfoRow(infoPanel, "Last Name:", doctor.getLName());
            addInfoRow(infoPanel, "Gender:", doctor.getGender());
            addInfoRow(infoPanel, "Phone Number:", doctor.getPhoneNo());
            addInfoRow(infoPanel, "Specialization:", doctor.getSpecialization());
            addInfoRow(infoPanel, "Work Shift:", doctor.getWorkShift());
            addInfoRow(infoPanel, "Email:", doctor.getEmail());
            addInfoRow(infoPanel, "Birth Date:", doctor.getBDate().toString());
            addInfoRow(infoPanel, "Salary:", String.format("%.2f", doctor.getSalary()));
        } else {
            JLabel notFoundLabel = new JLabel("Doctor not found.", SwingConstants.CENTER);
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

        // Remove lambda and replace with anonymous inner class
        backButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new DoctorHomePage(doctorId).setVisible(true); // Or the correct previous page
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

    public static void main(String[] args) {
        new ViewDoctorProfilePage(1); // Example usage
    }
}
