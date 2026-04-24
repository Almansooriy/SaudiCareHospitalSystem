package admin;

import services.AdminService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

public class ViewDoctorPage extends JFrame {

    private JTable doctorTable;
    private DefaultTableModel tableModel;
    private JButton viewButton, manageButton, backButton;

    public ViewDoctorPage(int adminId) {
        setTitle("View All Doctors");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Background Panel with image
        setContentPane(new JLabel(new ImageIcon("./image/bg green 2.2.jpg")));
        setLayout(null);

        // Logo
        JLabel logoLabel = new JLabel(new ImageIcon("./image/logo.png"));
        logoLabel.setBounds(700, 10, 300, 100); 
        add(logoLabel);

        // Title
        JLabel titleLabel = new JLabel("All Doctors");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.BLACK); 
        titleLabel.setBounds(350, 20, 400, 40);
        add(titleLabel);

        // Show button
        viewButton = new JButton("Show All Doctors");
        viewButton.setFont(new Font("Arial", Font.PLAIN, 16));
        viewButton.setBounds(300, 100, 180, 35);
        add(viewButton);

        // Manage Doctors button
        manageButton = new JButton("Manage Doctors");
        manageButton.setFont(new Font("Arial", Font.PLAIN, 16));
        manageButton.setBounds(500, 100, 180, 35);
        add(manageButton);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 16));
        backButton.setBounds(20, 100, 70, 35);
        add(backButton);

        // Table
        String[] columns = {
            "ID", "First Name", "Last Name", "Gender", "Phone", "Specialization",
            "Work Shift", "Email", "Salary", "Birth Date", "Username"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        doctorTable = new JTable(tableModel);
        doctorTable.setFont(new Font("Arial", Font.PLAIN, 16));
        doctorTable.setRowHeight(24);
        doctorTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        doctorTable.setAutoCreateRowSorter(true);
        doctorTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(doctorTable);
        scrollPane.setBounds(30, 160, 920, 380);
        add(scrollPane);

        // Button actions
        viewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadDoctorData();
            }
        });

        manageButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ManageDoctorPage(adminId);
                dispose();
            }
        });

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AdminHomePage(adminId).setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }

    private void loadDoctorData() {
        tableModel.setRowCount(0);
        List<Map<String, Object>> doctors = AdminService.getAllDoctors();
        for (Map<String, Object> doctor : doctors) {
            tableModel.addRow(new Object[]{
                doctor.get("ID"),
                doctor.get("First Name"),
                doctor.get("Last Name"),
                doctor.get("Gender"),
                doctor.get("Phone"),
                doctor.get("Specialization"),
                doctor.get("Work Shift"),
                doctor.get("Email"),
                doctor.get("Salary"),
                doctor.get("Birth Date"),
                doctor.get("Username")
            });
        }
    }
}
