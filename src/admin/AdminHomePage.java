package admin;

import backend.Admin;
import backend.Session;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import login.LoginPage;

public class AdminHomePage extends JFrame {

    private JButton addDoctorButton;
    private JButton manageDoctorButton;
    private JButton viewDoctorButton;
    private JButton viewPatientButton;
    private JButton viewAdminProfileButton;
    private JButton viewAllEmployeesButton;
    private JButton viewAllPatientsButton;
    private JButton logoutButton;

    public AdminHomePage(int adminId) {
        setTitle("Admin Home");
        setSize(1050, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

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

        // Logo panel
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoPanel.setOpaque(false);
        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png"));
        logoPanel.add(logoLabel);
        backgroundPanel.add(logoPanel, BorderLayout.NORTH);

        // Main categorized panel
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 30, 10));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Admin section
        JPanel adminPanel = createCategoryPanel("Admin Related:");
        viewAdminProfileButton = createStyledButton("Admin Profile");
        viewAllEmployeesButton = createStyledButton("View All Employees");
        adminPanel.add(viewAdminProfileButton);
        adminPanel.add(viewAllEmployeesButton);

        // Doctor section
        JPanel doctorPanel = createCategoryPanel("Doctor Related:");
        addDoctorButton = createStyledButton("Add Doctor");
        manageDoctorButton = createStyledButton("Manage Doctor");
        viewDoctorButton = createStyledButton("View All Doctors");
        doctorPanel.add(addDoctorButton);
        doctorPanel.add(manageDoctorButton);
        doctorPanel.add(viewDoctorButton);

        // Patient section
        JPanel patientPanel = createCategoryPanel("Patient Related:");
        viewAllPatientsButton = createStyledButton("View All Patients");
        patientPanel.add(viewAllPatientsButton);

        centerPanel.add(adminPanel);
        centerPanel.add(doctorPanel);
        centerPanel.add(patientPanel);

        backgroundPanel.add(centerPanel, BorderLayout.CENTER);

        // Logout button
        JPanel logoutPanel = new JPanel();
        logoutPanel.setOpaque(false);
        logoutButton = new JButton("Logout");
        logoutButton.setBackground(Color.WHITE);
        logoutButton.setForeground(Color.BLACK);
        logoutButton.setFocusPainted(false);
        logoutButton.setPreferredSize(new Dimension(100, 30));
        logoutPanel.add(logoutButton);
        backgroundPanel.add(logoutPanel, BorderLayout.SOUTH);

        setContentPane(backgroundPanel);

        // Button Actions
        addDoctorButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AddDoctorPage(adminId).setVisible(true);
                dispose();
            }
        });

        manageDoctorButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ManageDoctorPage(adminId).setVisible(true);
                dispose();
            }
        });

        viewDoctorButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ViewDoctorPage(adminId).setVisible(true);
                dispose();
            }
        });

        viewAllPatientsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ViewPatientPageAdmin(adminId).setVisible(true);
                dispose();
            }
        });

        viewAllEmployeesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ViewAllEmployeesPage(adminId).setVisible(true);
                dispose();
            }
        });

        viewAdminProfileButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AdminProfilePage(adminId).setVisible(true);
                dispose();
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirmation = JOptionPane.showConfirmDialog(
                        AdminHomePage.this,
                        "Are you sure you want to logout?",
                        "Logout Confirmation",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirmation == JOptionPane.YES_OPTION) {
                    new LoginPage().setVisible(true);
                    dispose();
                }
            }
        });

        setVisible(true);
    }

    private JPanel createCategoryPanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel label = new JLabel(title);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(new Color(0, 102, 0));

        panel.add(label);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        return panel;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(Color.WHITE);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        button.setMaximumSize(new Dimension(200, 40));
        return button;
    }
}
