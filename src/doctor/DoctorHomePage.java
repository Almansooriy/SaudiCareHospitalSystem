package doctor;

import javax.swing.*;
import java.awt.*;
import login.LoginPage;

public class DoctorHomePage extends JFrame {
    private JButton viewAppointmentsButton;
    private JButton viewPatientsButton;
    private JButton ViewPatientRecordPage;
    private JButton viewProfileButton;
    private JButton logoutButton;

    public DoctorHomePage(int doctorId) {
        setTitle("Doctor Home");
        setSize(1050, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Background panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon backgroundIcon = new ImageIcon("./image/bg green 2.2.jpg"); // Your background image
                g.drawImage(backgroundIcon.getImage(), 0, 0, getWidth(), getHeight(), null);
            }
        };
        backgroundPanel.setLayout(new BorderLayout());

        // Logo panel
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoPanel.setOpaque(false);
        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png")); // Your logo image
        logoPanel.add(logoLabel);

        backgroundPanel.add(logoPanel, BorderLayout.NORTH);

        // Main buttons panel (4 buttons horizontal)
        JPanel mainButtonPanel = new JPanel(new GridLayout(1, 4, 40, 10));
        mainButtonPanel.setOpaque(false);
        mainButtonPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 50)); // Padding

        // Create icon buttons with sizes matching images
        viewAppointmentsButton = createIconButton("", "./image/1.png");
        viewPatientsButton = createIconButton("", "./image/2.png");
        ViewPatientRecordPage = createIconButton("", "./image/3.png");
        viewProfileButton = createIconButton("", "./image/4.png");

        mainButtonPanel.add(viewAppointmentsButton);
        mainButtonPanel.add(viewPatientsButton);
        mainButtonPanel.add(ViewPatientRecordPage);
        mainButtonPanel.add(viewProfileButton);

        backgroundPanel.add(mainButtonPanel, BorderLayout.CENTER);

        // Logout button panel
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

        // Button actions
        viewAppointmentsButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new ShowAppointmentsPage(doctorId).setVisible(true);
                dispose();
            }
        });

        viewPatientsButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new viewPatientPage(doctorId).setVisible(true);
                dispose();
            }
        });

        ViewPatientRecordPage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new ViewPatientRecordPage(doctorId).setVisible(true);
                dispose();
            }
        });

        viewProfileButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new ViewDoctorProfilePage(doctorId).setVisible(true);
                dispose();
            }
        });

        logoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                int confirmation = JOptionPane.showConfirmDialog(
                        DoctorHomePage.this,
                        "Are you sure you want to logout?",
                        "Logout Confirmation",
                        JOptionPane.YES_NO_OPTION
                );

                // If the user confirms logout (YES)
                if (confirmation == JOptionPane.YES_OPTION) {
                    // Close the current page
                    DoctorHomePage.this.dispose(); // This will close the current window (doctor/patient home page)

                    // Open the login page again
                    new LoginPage().setVisible(true); // Assuming your login page class is LoginPage
                }
            }
        });

        setVisible(true);
    }

    DoctorHomePage() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    // Helper method to create icon buttons
    private JButton createIconButton(String text, String iconPath) {
        // Create the ImageIcon from the specified path
        ImageIcon icon = new ImageIcon(iconPath);
        
        // Create the button with the icon
        JButton button = new JButton(text, icon);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setBackground(Color.WHITE);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // Set the preferred size of the button based on the image icon's size
        button.setPreferredSize(new Dimension(icon.getIconWidth(), icon.getIconHeight()));
        
        return button;
    }
}
