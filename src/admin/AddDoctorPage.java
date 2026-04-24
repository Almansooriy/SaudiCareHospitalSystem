package admin;

import backend.Admin;
import services.AdminService;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class AddDoctorPage extends JFrame {
    private JTextField fnameField, lnameField, phoneField, emailField, salaryField, usernameField;
    private JPasswordField passwordField;
    private JRadioButton maleButton, femaleButton;
    private JComboBox<String> dayComboBox, monthComboBox, yearComboBox;
    private JComboBox<String> specializationComboBox, workShiftComboBox;
    private JButton addButton, backButton;
    private JLabel background;
    private Admin admin;

    public AddDoctorPage(int adminId) {
        setTitle("Add Doctor");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        background = new JLabel(new ImageIcon("./image/bg green 2.2.jpg"));
        background.setBounds(0, 0, 900, 700);
        setContentPane(background);
        background.setLayout(null);

        JLabel logo = new JLabel(new ImageIcon("./image/logo.png"));
        logo.setBounds(500, 10, 250, 100);
        background.add(logo);

        int labelX = 50, fieldX = 200, y = 100, h = 30, spacing = 40;

        JLabel fnameLabel = new JLabel("First Name:");
        fnameLabel.setBounds(labelX, y, 120, h);
        background.add(fnameLabel);
        fnameField = new JTextField();
        fnameField.setBounds(fieldX, y, 150, h);
        background.add(fnameField);

        y += spacing;
        JLabel lnameLabel = new JLabel("Last Name:");
        lnameLabel.setBounds(labelX, y, 120, h);
        background.add(lnameLabel);
        lnameField = new JTextField();
        lnameField.setBounds(fieldX, y, 150, h);
        background.add(lnameField);

        y += spacing;
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(labelX, y, 120, h);
        background.add(genderLabel);
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        maleButton.setBounds(fieldX, y, 70, h);
        femaleButton.setBounds(fieldX + 80, y, 80, h);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        background.add(maleButton);
        background.add(femaleButton);

        y += spacing;
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(labelX, y, 120, h);
        background.add(phoneLabel);
        phoneField = new JTextField();
        phoneField.setBounds(fieldX, y, 150, h);
        background.add(phoneField);

        y += spacing;
        JLabel specializationLabel = new JLabel("Specialization:");
        specializationLabel.setBounds(labelX, y, 120, h);
        background.add(specializationLabel);
        specializationComboBox = new JComboBox<>(new String[] {
            "General Practitioner", "Cardiologist", "Dermatologist", "Neurologist", 
            "Pediatrician", "Oncologist", "Orthopedic", "Psychiatrist"
        });
        specializationComboBox.setBounds(fieldX, y, 150, h);
        background.add(specializationComboBox);

        y += spacing;
        JLabel workShiftLabel = new JLabel("Work Shift:");
        workShiftLabel.setBounds(labelX, y, 120, h);
        background.add(workShiftLabel);
        workShiftComboBox = new JComboBox<>(new String[] {
            "Morning", "Afternoon", "Evening", "Night"
        });
        workShiftComboBox.setBounds(fieldX, y, 150, h);
        background.add(workShiftComboBox);

        y += spacing;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(labelX, y, 120, h);
        background.add(emailLabel);
        emailField = new JTextField();
        emailField.setBounds(fieldX, y, 150, h);
        background.add(emailField);

        y += spacing;
        JLabel salaryLabel = new JLabel("Salary:");
        salaryLabel.setBounds(labelX, y, 120, h);
        background.add(salaryLabel);
        salaryField = new JTextField();
        salaryField.setBounds(fieldX, y, 150, h);
        background.add(salaryField);

        y += spacing;
        JLabel bdateLabel = new JLabel("Birth Date:");
        bdateLabel.setBounds(labelX, y, 120, h);
        background.add(bdateLabel);

        dayComboBox = new JComboBox<>(new String[] {
            "01", "02", "03", "04", "05", "06", "07", "08", "09", "10",
            "11", "12", "13", "14", "15", "16", "17", "18", "19", "20",
            "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"
        });
        monthComboBox = new JComboBox<>(new String[] {
            "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"
        });
        yearComboBox = new JComboBox<>(new String[] {
            "1969", "1970", "1971", "1972", "1973", "1974", "1975", "1976", "1977", "1978",
            "1979", "1980", "1981", "1982", "1983", "1984", "1985", "1986", "1987", "1988", "1989", "1990",
            "1991", "1992", "1993", "1994", "1995", "1996", "1997", "1998", "1999", "2000",
            "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010"
        });
        dayComboBox.setBounds(fieldX, y, 50, h);
        monthComboBox.setBounds(fieldX + 60, y, 50, h);
        yearComboBox.setBounds(fieldX + 120, y, 70, h);
        background.add(dayComboBox);
        background.add(monthComboBox);
        background.add(yearComboBox);

        y += spacing;
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(labelX, y, 120, h);
        background.add(usernameLabel);
        usernameField = new JTextField();
        usernameField.setBounds(fieldX, y, 150, h);
        background.add(usernameField);

        y += spacing;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(labelX, y, 120, h);
        background.add(passwordLabel);
        passwordField = new JPasswordField();
        passwordField.setBounds(fieldX, y, 150, h);
        background.add(passwordField);

        addButton = new JButton("Add Doctor");
        addButton.setBounds(150, y + 50, 120, 30);
        background.add(addButton);

        backButton = new JButton("Back");
        backButton.setBounds(280, y + 50, 100, 30);
        background.add(backButton);

        addButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                try {
                    if (fnameField.getText().trim().isEmpty() ||
                        lnameField.getText().trim().isEmpty() ||
                        (!maleButton.isSelected() && !femaleButton.isSelected()) ||
                        phoneField.getText().trim().isEmpty() ||
                        specializationComboBox.getSelectedItem() == null ||
                        workShiftComboBox.getSelectedItem() == null ||
                        emailField.getText().trim().isEmpty() ||
                        salaryField.getText().trim().isEmpty() ||
                        dayComboBox.getSelectedItem() == null ||
                        monthComboBox.getSelectedItem() == null ||
                        yearComboBox.getSelectedItem() == null ||
                        usernameField.getText().trim().isEmpty() ||
                        passwordField.getPassword().length == 0) {

                        JOptionPane.showMessageDialog(AddDoctorPage.this, "Please fill in all the fields.", "Missing Information", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    String gender = maleButton.isSelected() ? "Male" : "Female";
                    String birthDateStr = yearComboBox.getSelectedItem() + "-" +
                                          monthComboBox.getSelectedItem() + "-" +
                                          dayComboBox.getSelectedItem();
                    Date birthDate = Date.valueOf(birthDateStr);

                    boolean success = AdminService.addDoctor(
                        fnameField.getText().trim(),
                        lnameField.getText().trim(),
                        gender,
                        phoneField.getText().trim(),
                        specializationComboBox.getSelectedItem().toString(),
                        workShiftComboBox.getSelectedItem().toString(),
                        emailField.getText().trim(),
                        Double.parseDouble(salaryField.getText().trim()),
                        birthDate,
                        usernameField.getText().trim(),
                        new String(passwordField.getPassword())
                    );

                    if (success) {
                        JOptionPane.showMessageDialog(AddDoctorPage.this, "Doctor Added Successfully!");
                        new AdminHomePage(adminId).setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(AddDoctorPage.this, "Failed to add doctor. Please try again.");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(AddDoctorPage.this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        backButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new AdminHomePage(adminId).setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }
}
