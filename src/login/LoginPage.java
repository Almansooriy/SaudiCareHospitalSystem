package login;

import backend.Admin;
import backend.Doctor;
import backend.Patient;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import services.AccountService;
import services.DoctorService;
import services.PatientService;
import services.AdminService;

public class LoginPage extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, backButton;
    private JRadioButton adminRadioButton, doctorRadioButton, patientRadioButton;
    private ButtonGroup roleGroup;

    public LoginPage() {
        setTitle("SaudiCare Hospital - Login");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // LayeredPane to hold background and form separately
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(1000, 750));

        // Background Panel (only image)
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon backgroundIcon = new ImageIcon("./image/bg green 2.2.jpg");
                g.drawImage(backgroundIcon.getImage(), 0, 0, getWidth(), getHeight(), null);
            }
        };
        backgroundPanel.setBounds(0, 0, 1000, 750);

        // Form Panel (transparent panel on top)
        JPanel formPanel = new JPanel();
        formPanel.setBounds(200, 50, 600, 650); // adjust size and position
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);

        // Logo
        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png"));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title
        JLabel titleLabel = new JLabel("Welcome to SaudiCare");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setForeground(new Color(0, 102, 0));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Your health is our priority.");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitleLabel.setForeground(Color.BLACK);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel loginInfoLabel = new JLabel("Please log in to access your medical records");
        loginInfoLabel.setFont(new Font("Arial", Font.BOLD, 20));
        loginInfoLabel.setForeground(new Color(0, 153, 0));
        loginInfoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(logoLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(titleLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(subtitleLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(loginInfoLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Username
        JPanel usernamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        usernamePanel.setOpaque(false);
        JLabel usernameIcon = new JLabel(new ImageIcon("./image/user_icon.png"));
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 16));
        usernameField.setText("");

        usernamePanel.add(usernameIcon);
        usernamePanel.add(usernameLabel);
        usernamePanel.add(usernameField);

        // Password
        JPanel passwordPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        passwordPanel.setOpaque(false);
        JLabel passwordIcon = new JLabel(new ImageIcon("./image/password_icon.png"));
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordField.setText("");

        passwordPanel.add(passwordIcon);
        passwordPanel.add(passwordLabel);
        passwordPanel.add(passwordField);

        formPanel.add(usernamePanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(passwordPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        // Role Selection (Radio Buttons)
        JPanel rolePanel = new JPanel();
        rolePanel.setOpaque(false);
        rolePanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 5)); // Add spacing between buttons

        adminRadioButton = new JRadioButton("Admin");
        adminRadioButton.setFont(new Font("Arial", Font.BOLD, 24)); // Bigger font
        adminRadioButton.setOpaque(false); // Remove background
        adminRadioButton.setFocusPainted(false); // Optional: cleaner look

        doctorRadioButton = new JRadioButton("Doctor");
        doctorRadioButton.setFont(new Font("Arial", Font.BOLD, 24)); // Bigger font
        doctorRadioButton.setOpaque(false); // Remove background
        doctorRadioButton.setFocusPainted(false);

        patientRadioButton = new JRadioButton("Patient");
        patientRadioButton.setFont(new Font("Arial", Font.BOLD, 24)); // Bigger font
        patientRadioButton.setOpaque(false); // Remove background
        patientRadioButton.setFocusPainted(false);

        // Grouping radio buttons
        roleGroup = new ButtonGroup();
        roleGroup.add(adminRadioButton);
        roleGroup.add(doctorRadioButton);
        roleGroup.add(patientRadioButton);

        rolePanel.add(adminRadioButton);
        rolePanel.add(doctorRadioButton);
        rolePanel.add(patientRadioButton);

        formPanel.add(rolePanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 50));
        buttonPanel.setOpaque(false);

        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 20));
        loginButton.setPreferredSize(new Dimension(150, 50));

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 20));
        backButton.setPreferredSize(new Dimension(150, 50));

        buttonPanel.add(backButton);
        buttonPanel.add(loginButton);

        formPanel.add(buttonPanel);

        // Add panels to layered pane
        layeredPane.add(backgroundPanel, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(formPanel, JLayeredPane.PALETTE_LAYER);

        setContentPane(layeredPane);

        // Button Actions
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Check which role is selected
                if (adminRadioButton.isSelected()) {
                    if (AccountService.login(username, password)) {
                        // Get Admin_ID from Account table
                        int adminId = AccountService.getAdminIdByCredentials(username, password);

                        if (adminId != -1) {
                            // Admin ID found, fetch Admin details from Administrator table
                            Admin admin = AdminService.fetchAdminById(adminId);

                            if (admin != null) {
                                JOptionPane.showMessageDialog(null, "Admin login successful! Admin ID: " + admin.getAdminId());
                                new admin.AdminHomePage(adminId).setVisible(true); // Pass adminId to the next page
                                dispose();
                            } else {
                                JOptionPane.showMessageDialog(null, "Admin not found in the Administrator table.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid admin credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid admin credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else if (doctorRadioButton.isSelected()) {
                    // Call the login method to get the Doctor object
                    Doctor doctor = DoctorService.login(username, password);

                    if (doctor != null) {
                        int doctorId = doctor.getDoctorId(); 

                        JOptionPane.showMessageDialog(null, "Doctor login successful! Doctor ID: " + doctorId);

                        new doctor.DoctorHomePage(doctorId).setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid doctor credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else if (patientRadioButton.isSelected()) {
                    // Call the login method to get the Patient object
                    Patient patient = PatientService.login(username, password);

                    if (patient != null) {
                        // Patient login successful, now fetch the Patient_ID from the Patient object
                        int patientId = patient.getPatientId(); // Access Patient_ID directly from the Patient object

                        // Display a successful login message
                        JOptionPane.showMessageDialog(null, "Patient login successful! Patient ID: " + patientId);

                        // Open the PatientHomePage with the Patient_ID
                        new patient.PatientHomePage(patientId).setVisible(true);
                        dispose();
                    } else {
                        // If login failed
                        JOptionPane.showMessageDialog(null, "Invalid patient credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a role!", "Error", JOptionPane.ERROR_MESSAGE);
                }

            }
        });

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new HomePage().setVisible(true);
                dispose();  
            }
        });

        setVisible(true);
    }
}
