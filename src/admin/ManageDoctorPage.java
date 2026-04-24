package admin;

import backend.Admin;
import services.DoctorService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class ManageDoctorPage extends JFrame {

    private JTextField doctorIdField, firstNameField, lastNameField, phoneField, emailField, salaryField;
    private JComboBox<String> dayComboBox, monthComboBox, yearComboBox, specializationComboBox, workShiftComboBox;
    private JRadioButton femaleButton, maleButton;
    private JButton searchButton, updateButton, deleteButton, backButton;
    private ButtonGroup genderGroup;

    public ManageDoctorPage(int adminId) {
        setTitle("Manage Doctors");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Layered pane to separate background and components
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(1000, 750));

        // Background Panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bg = new ImageIcon("./image/bg green 2.2.jpg"); // <-- your background
                g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), null);
            }
        };
        backgroundPanel.setBounds(0, 0, 1000, 750);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setOpaque(false);
        formPanel.setBounds(0, 0, 1000, 750);

        // Logo
        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png")); // <-- your logo
        logoLabel.setBounds(600, 20, 300, 150);
        formPanel.add(logoLabel);

        // Labels and Fields
        JLabel searchLabel = new JLabel("Enter Doctor ID to search");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 16));
        searchLabel.setBounds(50, 50, 300, 30);
        formPanel.add(searchLabel);

        JLabel doctorIdLabel = new JLabel("Doctor ID:");
        doctorIdLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        doctorIdLabel.setBounds(50, 90, 100, 30);
        formPanel.add(doctorIdLabel);

        doctorIdField = new JTextField();
        doctorIdField.setBounds(150, 90, 150, 30);
        formPanel.add(doctorIdField); // Now editable for input

        searchButton = new JButton("Search");
        searchButton.setBounds(320, 90, 100, 30);
        formPanel.add(searchButton);

        // First Name
        JLabel firstNameLabel = new JLabel("First Name:");
        firstNameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        firstNameLabel.setBounds(50, 140, 100, 30);
        formPanel.add(firstNameLabel);

        firstNameField = new JTextField();
        firstNameField.setBounds(150, 140, 150, 30);
        formPanel.add(firstNameField);

        // Last Name
        JLabel lastNameLabel = new JLabel("Last Name:");
        lastNameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        lastNameLabel.setBounds(320, 140, 100, 30);
        formPanel.add(lastNameLabel);

        lastNameField = new JTextField();
        lastNameField.setBounds(420, 140, 150, 30);
        formPanel.add(lastNameField);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        genderLabel.setBounds(50, 180, 100, 30);
        formPanel.add(genderLabel);

        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);

        maleButton.setBounds(150, 180, 70, 30);
        femaleButton.setBounds(230, 180, 80, 30);
        formPanel.add(maleButton);
        formPanel.add(femaleButton);

        // Phone Number
        JLabel phoneLabel = new JLabel("Phone No:");
        phoneLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        phoneLabel.setBounds(50, 220, 100, 30);
        formPanel.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(150, 220, 150, 30);
        formPanel.add(phoneField);

        // Specialization (ComboBox)
        JLabel specializationLabel = new JLabel("Specialization:");
        specializationLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        specializationLabel.setBounds(50, 260, 120, 30);
        formPanel.add(specializationLabel);

        specializationComboBox = new JComboBox<>(new String[]{"Cardiology", "Neurology", "Orthopedics", "Pediatrics", "General"}); // Example values
        specializationComboBox.setBounds(150, 260, 150, 30);
        formPanel.add(specializationComboBox);

        // Work Shift (ComboBox)
        JLabel workShiftLabel = new JLabel("Work Shift:");
        workShiftLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        workShiftLabel.setBounds(50, 300, 100, 30);
        formPanel.add(workShiftLabel);

        workShiftComboBox = new JComboBox<>(new String[]{"Morning", "Afternoon", "Night"}); // Example values
        workShiftComboBox.setBounds(150, 300, 150, 30);
        formPanel.add(workShiftComboBox);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        emailLabel.setBounds(50, 340, 100, 30);
        formPanel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 340, 150, 30);
        formPanel.add(emailField);

        // Salary
        JLabel salaryLabel = new JLabel("Salary:");
        salaryLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        salaryLabel.setBounds(50, 380, 100, 30);
        formPanel.add(salaryLabel);

        salaryField = new JTextField();
        salaryField.setBounds(150, 380, 150, 30);
        formPanel.add(salaryField);

        // Birth Date (Day, Month, Year)
        JLabel birthDateLabel = new JLabel("Birth Date:");
        birthDateLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        birthDateLabel.setBounds(50, 420, 100, 30);
        formPanel.add(birthDateLabel);

        dayComboBox = new JComboBox<>(new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"});
        monthComboBox = new JComboBox<>(new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"});
        yearComboBox = new JComboBox<>(new String[]{"1969", "1970", "1971", "1972", "1973", "1974", "1975", "1976", "1977", "1978", "1979", "1980", "1981", "1982", "1983", "1984", "1985", "1986", "1987", "1988", "1989", "1990", "1991", "1992", "1993", "1994", "1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010"});
        dayComboBox.setBounds(150, 420, 50, 30);
        monthComboBox.setBounds(210, 420, 50, 30);
        yearComboBox.setBounds(270, 420, 70, 30);
        formPanel.add(dayComboBox);
        formPanel.add(monthComboBox);
        formPanel.add(yearComboBox);

        // Buttons
        updateButton = new JButton("Update");
        updateButton.setBounds(400, 500, 100, 40);
        formPanel.add(updateButton);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(520, 500, 100, 40);
        formPanel.add(deleteButton);

        backButton = new JButton("Back");
        backButton.setBounds(640, 500, 100, 40);
        formPanel.add(backButton);

        // Add to layered pane
        layeredPane.add(backgroundPanel, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(formPanel, JLayeredPane.PALETTE_LAYER);

        setContentPane(layeredPane);

        // Action Listeners
        // Search Action - Search for a doctor by ID
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int doctorId = Integer.parseInt(doctorIdField.getText().trim());
                    ResultSet rs = DoctorService.searchDoctorById(doctorId);
                    if (rs.next()) {
                        doctorIdField.setText(String.valueOf(rs.getInt("Doctor_ID")));
                        firstNameField.setText(rs.getString("Fname"));
                        lastNameField.setText(rs.getString("Lname"));

                        String gender = rs.getString("Gender");
                        if ("M".equals(gender)) {
                            maleButton.setSelected(true);
                        } else {
                            femaleButton.setSelected(true);
                        }

                        phoneField.setText(rs.getString("Phone_no"));
                        specializationComboBox.setSelectedItem(rs.getString("Specialization"));
                        workShiftComboBox.setSelectedItem(rs.getString("Work_Shift"));
                        emailField.setText(rs.getString("Email"));
                        salaryField.setText(String.format("%.2f", rs.getDouble("Salary")));

                        java.sql.Date birthDate = rs.getDate("B_Date");
                        if (birthDate != null) {
                            String[] dateParts = birthDate.toString().split("-");
                            yearComboBox.setSelectedItem(dateParts[0]);
                            monthComboBox.setSelectedItem(dateParts[1]);
                            dayComboBox.setSelectedItem(dateParts[2]);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Doctor not found.");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Please enter a valid Doctor ID.");
                }
            }
        });

        // Delete Action - Delete doctor based on ID
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int doctorId = Integer.parseInt(doctorIdField.getText());
                    if (DoctorService.deleteDoctor(doctorId)) {

                        new AdminHomePage(adminId).setVisible(true);
                        JOptionPane.showMessageDialog(null, "Doctor Deleted Successfully!");

                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Doctor not found or error occurred.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid Doctor ID.");
                }
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get input values from the form
                int doctorId = Integer.parseInt(doctorIdField.getText());
                String firstName = firstNameField.getText().trim();
                String lastName = lastNameField.getText().trim();
                String phoneNumber = phoneField.getText().trim();
                String email = emailField.getText().trim();
                String specialization = (String) specializationComboBox.getSelectedItem();
                String workShift = (String) workShiftComboBox.getSelectedItem();
                double salary = Double.parseDouble(salaryField.getText().trim());

                // Get Gender
                String gender = null;
                if (maleButton.isSelected()) {
                    gender = "M";
                } else if (femaleButton.isSelected()) {
                    gender = "F";
                }

                // Get Birth Date
                String day = dayComboBox.getSelectedItem().toString();
                String month = monthComboBox.getSelectedItem().toString();
                String year = yearComboBox.getSelectedItem().toString();
                String birthDate = year + "-" + month + "-" + day;

                // Validate required fields
                if (firstName.isEmpty() || lastName.isEmpty() || phoneNumber.isEmpty() || email.isEmpty() || specialization.isEmpty() || workShift.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill in all the required fields.");
                } else {
                    // Call the updateDoctor method from the service
                    boolean isUpdated = DoctorService.updateDoctor(
                            doctorId,
                            firstName,
                            lastName,
                            birthDate,
                            gender,
                            specialization,
                            workShift,
                            salary,
                            phoneNumber,
                            email
                    );

                    if (isUpdated) {
                        JOptionPane.showMessageDialog(null, "Doctor details updated successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "An error occurred while updating the doctor details.");
                    }
                }
            }
        });

        // Back Action - Go back to Admin Home Page
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AdminHomePage(adminId).setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }
}
