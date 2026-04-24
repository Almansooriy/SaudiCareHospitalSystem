package login;

import backend.Account;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.*;
import services.PatientService;

public class SignupPage extends JFrame {

    private JTextField firstNameField, lastNameField, genderField, dobField, emailField, phoneField, usernameField, insuranceField, insuranceIdField;
    private JPasswordField passwordField;
    private JButton signupButton, backButton;

    public SignupPage() {
        setTitle("SaudiCare Hospital - Signup");
        setSize(1000, 850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(1000, 850));

        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bg = new ImageIcon("./image/bg green 2.2.jpg");
                g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), null);
            }
        };
        backgroundPanel.setBounds(0, 0, 1000, 850);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setOpaque(false);
        formPanel.setBounds(0, 0, 1000, 850);

        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png"));
        logoLabel.setBounds(280, 10, 300, 100);
        formPanel.add(logoLabel);

        JLabel signupLabel = new JLabel("Please sign up.");
        signupLabel.setFont(new Font("Arial", Font.BOLD, 22));
        signupLabel.setBounds(320, 110, 200, 30);
        formPanel.add(signupLabel);

        int labelX = 250, fieldX = 500, startY = 130, gapY = 50, fieldWidth = 250, fieldHeight = 30;
        Font labelFont = new Font("Arial", Font.BOLD, 18);

        // Create and position all form fields
        String[] labels = {"First Name", "Last Name", "Gender", "Date Of Birth(YYYY-MM-DD)", "E-mail", "Phone Number", "Insurance", "Insurance ID", "Username", "Password"};
        JTextField[] fields = new JTextField[labels.length - 1];

        for (int i = 0; i < labels.length; i++) {
            JLabel label = new JLabel(labels[i] + ":");
            label.setFont(labelFont);
            label.setBounds(labelX, startY + (i + 1) * gapY, 250, 30);
            formPanel.add(label);

            if (i == 9) { // Password
                passwordField = new JPasswordField("Enter password");
                passwordField.setBounds(fieldX, startY + (i + 1) * gapY, fieldWidth, fieldHeight);
                formPanel.add(passwordField);
                addPlaceholderBehavior(passwordField, "Enter password");
            } else {
                JTextField field = new JTextField("Enter " + labels[i].toLowerCase());
                field.setBounds(fieldX, startY + (i + 1) * gapY, fieldWidth, fieldHeight);
                formPanel.add(field);
                addPlaceholderBehavior(field, "Enter " + labels[i].toLowerCase());
                fields[i] = field;
            }
        }

        firstNameField = fields[0];
        lastNameField = fields[1];
        genderField = fields[2];
        dobField = fields[3];
        emailField = fields[4];
        phoneField = fields[5];
        insuranceField = fields[6];
        insuranceIdField = fields[7];
        usernameField = fields[8];

        signupButton = new JButton("Sign up");
        signupButton.setFont(new Font("Arial", Font.BOLD, 16));
        signupButton.setBounds(550, startY + 11 * gapY, 100, 40);
        formPanel.add(signupButton);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBounds(350, startY + 11 * gapY, 100, 40);
        formPanel.add(backButton);

        signupButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String fname = firstNameField.getText().trim();
                    String lname = lastNameField.getText().trim();
                    String gender = genderField.getText().trim();
                    String dob = dobField.getText().trim();
                    String email = emailField.getText().trim();
                    String phone = phoneField.getText().trim();
                    String insurance = insuranceField.getText().trim();
                    String insuranceId = insuranceIdField.getText().trim();
                    String username = usernameField.getText().trim();
                    String password = String.valueOf(passwordField.getPassword()).trim();

                    // Check for empty fields or default placeholders
                    if (fname.isEmpty() || fname.equals("Enter first name") ||
                        lname.isEmpty() || lname.equals("Enter last name") ||
                        gender.isEmpty() || gender.equals("Enter gender") ||
                        dob.isEmpty() || dob.equals("YYYY-MM-DD") ||
                        email.isEmpty() || email.equals("e.g., example@mail.com") ||
                        phone.isEmpty() || phone.equals("e.g., 05XXXXXXXX") ||
                        insurance.isEmpty() || insurance.equals("Enter insurance provider") ||
                        insuranceId.isEmpty() || insuranceId.equals("Enter insurance id") ||
                        username.isEmpty() || username.equals("Enter username") ||
                        password.isEmpty() || password.equals("Enter password")) {

                        JOptionPane.showMessageDialog(null, "All fields must be filled correctly!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Validate email format
                    Pattern emailPattern = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
                    if (!emailPattern.matcher(email).matches()) {
                        JOptionPane.showMessageDialog(null, "Invalid email format!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Validate Saudi phone number format
                    Pattern phonePattern = Pattern.compile("^05\\d{8}$");
                    if (!phonePattern.matcher(phone).matches()) {
                        JOptionPane.showMessageDialog(null, "Invalid phone number! Must start with 05 and be 10 digits.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Validate password length
                    if (password.length() < 4) {
                        JOptionPane.showMessageDialog(null, "Password must be at least 4 characters.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Check if username exists
                    if (PatientService.isUsernameTaken(username)) {
                        JOptionPane.showMessageDialog(null, "Username already exists. Choose another.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Register user
                    boolean added = PatientService.addPatient(fname, lname, gender, dob, phone, email, insurance, insuranceId, username, password);

                    if (added) {
                        JOptionPane.showMessageDialog(null, "Signup Successful! Please Login.");
                        new LoginPage().setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Signup Failed!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Unexpected error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        backButton.addActionListener(e -> {
            new LoginPage().setVisible(true);
            dispose();
        });

        layeredPane.add(backgroundPanel, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(formPanel, JLayeredPane.PALETTE_LAYER);
        add(layeredPane);
    }

    private void addPlaceholderBehavior(JTextField textField, String placeholder) {
        textField.setForeground(Color.GRAY);
        textField.addFocusListener(new FocusListener() {
            public void focusGained(FocusEvent e) {
                if (textField.getText().equalsIgnoreCase(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText(placeholder);
                    textField.setForeground(Color.GRAY);
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SignupPage().setVisible(true));
    }
}
