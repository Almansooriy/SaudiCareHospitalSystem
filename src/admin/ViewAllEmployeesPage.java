package admin;

import services.AdminService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

public class ViewAllEmployeesPage extends JFrame {

    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JButton viewButton, backButton;

    public ViewAllEmployeesPage(int adminId) {
        setTitle("View All Employees");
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
        JLabel titleLabel = new JLabel("All Employees");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(350, 20, 400, 40);
        add(titleLabel);

        // Show button
        viewButton = new JButton("Show All Employees");
        viewButton.setFont(new Font("Arial", Font.PLAIN, 16));
        viewButton.setBounds(350, 100, 200, 35);
        add(viewButton);

        // Back button
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 16));
        backButton.setBounds(20, 100, 80, 35);
        add(backButton);

        // Table setup
        String[] columns = {
            "ID", "First Name", "Last Name", "Gender", "Phone", "Specialization",
            "Work Shift", "Email", "Salary", "Birth Date", "Username", "Role"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        employeeTable = new JTable(tableModel);
        employeeTable.setFont(new Font("Arial", Font.PLAIN, 14));
        employeeTable.setRowHeight(22);
        employeeTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        employeeTable.setAutoCreateRowSorter(true);
        employeeTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBounds(30, 160, 920, 380);
        add(scrollPane);

        // Action listeners
        viewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadEmployeeData();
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

    private void loadEmployeeData() {
        tableModel.setRowCount(0);
        List<Map<String, Object>> employees = AdminService.getAllEmployees();

        for (Map<String, Object> emp : employees) {
            tableModel.addRow(new Object[]{
                emp.get("ID"),
                emp.get("First Name"),
                emp.get("Last Name"),
                emp.get("Gender"),
                emp.get("Phone"),
                emp.get("Specialization"),
                emp.get("Work Shift"),
                emp.get("Email"),
                emp.get("Salary"),
                emp.get("Birth Date"),
                emp.get("Username"),
                emp.get("Role")
            });
        }
    }
}
