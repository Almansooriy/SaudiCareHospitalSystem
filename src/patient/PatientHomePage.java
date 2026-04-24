package patient;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import login.LoginPage;

public class PatientHomePage extends JFrame {

    private JButton bookAppointmentButton;
    private JButton viewMedicalRecordButton;
    private JButton viewAppointmentsButton;
    private JButton viewBillsButton;
    private JButton viewProfileButton;

    public PatientHomePage(int patientId) {
        setTitle("SaudiCare Hospital - Patient Home Page");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(1000, 750));

        // Background Panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bg = new ImageIcon("./image/bg green 2.2.jpg");
                g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), null);
            }
        };
        backgroundPanel.setBounds(0, 0, 1000, 750);

        // Foreground Panel
        JPanel foregroundPanel = new JPanel();
        foregroundPanel.setLayout(null);
        foregroundPanel.setOpaque(false);
        foregroundPanel.setBounds(0, 0, 1000, 750);

        // Logo
        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png"));
        logoLabel.setBounds(350, 20, 300, 100);
        foregroundPanel.add(logoLabel);

        // Title
        JLabel titleLabel = new JLabel("Patient Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 128, 0));
        titleLabel.setBounds(350, 120, 300, 30);
        foregroundPanel.add(titleLabel);

        // Buttons
        int buttonWidth = 300;
        int buttonHeight = 40;
        int buttonX = 350;
        int startY = 180;
        int gapY = 60;

        Font buttonFont = new Font("Arial", Font.BOLD, 18);
        Color buttonBackground = Color.WHITE;
        Color buttonTextColor = Color.BLACK;

        bookAppointmentButton = createStyledButton("Book Appointment", buttonFont, buttonBackground, buttonTextColor);
        bookAppointmentButton.setBounds(buttonX, startY, buttonWidth, buttonHeight);
        foregroundPanel.add(bookAppointmentButton);

        viewMedicalRecordButton = createStyledButton("View Medical Record", buttonFont, buttonBackground, buttonTextColor);
        viewMedicalRecordButton.setBounds(buttonX, startY + gapY, buttonWidth, buttonHeight);
        foregroundPanel.add(viewMedicalRecordButton);

        viewAppointmentsButton = createStyledButton("View My Appointments", buttonFont, buttonBackground, buttonTextColor);
        viewAppointmentsButton.setBounds(buttonX, startY + 2 * gapY, buttonWidth, buttonHeight);
        foregroundPanel.add(viewAppointmentsButton);

        viewBillsButton = createStyledButton("View Bills", buttonFont, buttonBackground, buttonTextColor);
        viewBillsButton.setBounds(buttonX, startY + 3 * gapY, buttonWidth, buttonHeight);
        foregroundPanel.add(viewBillsButton);

        viewProfileButton = createStyledButton("View Profile", buttonFont, buttonBackground, buttonTextColor);
        viewProfileButton.setBounds(buttonX, startY + 4 * gapY, buttonWidth, buttonHeight);
        foregroundPanel.add(viewProfileButton);

        // Logout Button
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        logoutButton.setBackground(Color.WHITE);
        logoutButton.setForeground(Color.BLACK);
        logoutButton.setFocusPainted(false);
        logoutButton.setBounds(430, 560, 120, 30);
        foregroundPanel.add(logoutButton);

        // Logout Action
        logoutButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirmation = JOptionPane.showConfirmDialog(
                        PatientHomePage.this,
                        "Are you sure you want to logout?",
                        "Logout Confirmation",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirmation == JOptionPane.YES_OPTION) {
                    PatientHomePage.this.dispose();
                    new LoginPage().setVisible(true);
                }
            }
        });

        // Action Listeners
        bookAppointmentButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookAppointmentPage(patientId).setVisible(true);
                dispose();
            }
        });

        viewMedicalRecordButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewMedicalRecordPage(patientId).setVisible(true);
                dispose();
            }
        });

        viewAppointmentsButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewAppointmentsPage(patientId).setVisible(true);
                dispose();
            }
        });

        viewBillsButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewBillsPage(patientId).setVisible(true);
                dispose();
            }
        });

        viewProfileButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewProfilePage(patientId).setVisible(true);
                dispose();
            }
        });

        // Add Panels to Layered Pane
        layeredPane.add(backgroundPanel, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(foregroundPanel, JLayeredPane.PALETTE_LAYER);

        setContentPane(layeredPane);
        setVisible(true);
    }

    private JButton createStyledButton(String text, Font font, Color bg, Color fg) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        return button;
    }
}
