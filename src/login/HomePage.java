package login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame {
    private JButton loginButton, signupButton, exitButton;

    public HomePage() {
        setTitle("SaudiCare Hospital - Welcome");
        setSize(1000, 750);
        setLocationRelativeTo(null); // Center the JFrame on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel for background
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Set background image
                ImageIcon icon = new ImageIcon("./image/bg green 2.2.jpg");
                g.drawImage(icon.getImage(), 0, 0, getWidth(), getHeight(), null); 
            }
        };
        backgroundPanel.setLayout(new BorderLayout());

        // Create a panel for the welcome content
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setOpaque(false); // Transparent background

        JLabel welcomeLabel = new JLabel("Welcome to SaudiCare");
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 36));
        welcomeLabel.setForeground(new Color(0, 102, 0)); // Dark green color

        JLabel line1 = new JLabel("We strive to make your healthcare experience easier and more comfortable");
        line1.setAlignmentX(Component.CENTER_ALIGNMENT);
        line1.setFont(new Font("Arial", Font.BOLD, 20));
        line1.setForeground(new Color(0, 102, 0));

        JLabel line2 = new JLabel("we are dedicated to providing you with seamless services all in one place");
        line2.setAlignmentX(Component.CENTER_ALIGNMENT);
        line2.setFont(new Font("Arial", Font.BOLD, 20));
        line2.setForeground(new Color(0, 102, 0));

        JLabel line3 = new JLabel("Your well-being is our mission");
        line3.setAlignmentX(Component.CENTER_ALIGNMENT);
        line3.setFont(new Font("Arial", Font.BOLD, 20));
        line3.setForeground(new Color(0, 102, 0));

        welcomePanel.add(Box.createRigidArea(new Dimension(0, 50)));
        welcomePanel.add(welcomeLabel);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 30)));
        welcomePanel.add(line1);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        welcomePanel.add(line2);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        welcomePanel.add(line3);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 50)));

        // Create a panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 20));

        loginButton = new JButton("Login");
        signupButton = new JButton("Signup");
        exitButton = new JButton("Exit");

        Font buttonFont = new Font("Arial", Font.BOLD, 18);
        loginButton.setFont(buttonFont);
        signupButton.setFont(buttonFont);
        exitButton.setFont(buttonFont);

        Dimension buttonSize = new Dimension(150, 50);
        loginButton.setPreferredSize(buttonSize);
        signupButton.setPreferredSize(buttonSize);
        exitButton.setPreferredSize(new Dimension(80, 30)); // smaller exit button

        buttonPanel.add(loginButton);
        buttonPanel.add(signupButton);

        // Create a small panel for Exit button alone (bottom left)
        JPanel exitPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        exitPanel.setOpaque(false);
        exitPanel.add(exitButton);

        backgroundPanel.add(welcomePanel, BorderLayout.CENTER);
        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);
        backgroundPanel.add(exitPanel, BorderLayout.NORTH);

        setContentPane(backgroundPanel);

        // Replacing lambda with anonymous classes
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new LoginPage().setVisible(true); // You can create LoginForm separately
                dispose();
            }
        });

        signupButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new SignupPage().setVisible(true);
                dispose();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int option = JOptionPane.showConfirmDialog(null, "Do you want to close the application?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new HomePage();
    }
}
