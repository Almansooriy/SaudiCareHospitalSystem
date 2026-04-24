package patient;

import backend.Prescription;
import services.MedicalRecordService;
import services.BillingService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.List;
import java.math.BigDecimal;

public class ViewBillsPage extends JFrame {

    private BigDecimal subtotal = BigDecimal.ZERO;
    private final int patientId;
    private final MedicalRecordService service;
    private final BillingService billingService;
    private JTextArea billDetailsArea;
    private JLabel subtotalLabel;
    private JLabel billStatusLabel;

    public ViewBillsPage(int patientId) {
        this.patientId = patientId;
        this.service = new MedicalRecordService();
        this.billingService = new BillingService();

        setTitle("Prescription Bill Details");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new JLabel(new ImageIcon("./image/bg green 2.2.jpg")));
        setLayout(null);

        JLabel logo = new JLabel(new ImageIcon("./image/logo.png"));
        logo.setBounds(150, 10, 250, 70);
        add(logo);

        JLabel subtitle = new JLabel("MY BILL DETAILS", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.BOLD, 20));
        subtitle.setBounds(300, 70, 300, 25);
        add(subtitle);

        JLabel billLabel = new JLabel("Bill Details:");
        billLabel.setBounds(50, 120, 200, 20);
        add(billLabel);

        billDetailsArea = new JTextArea();
        JScrollPane billScroll = new JScrollPane(billDetailsArea);
        billScroll.setBounds(50, 140, 800, 400);
        add(billScroll);

        subtotalLabel = new JLabel("Subtotal: $0.00");
        subtotalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        subtotalLabel.setBounds(50, 550, 250, 30);
        add(subtotalLabel);

        billStatusLabel = new JLabel("Bill Status: ");
        billStatusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        billStatusLabel.setBounds(350, 550, 250, 30);
        add(billStatusLabel);

        JButton payBtn = new JButton("Pay");
        payBtn.setBounds(600, 550, 100, 30);
        add(payBtn);

        JButton saveBtn = new JButton("Save Bill");
        saveBtn.setBounds(50, 600, 150, 30);
        add(saveBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(200, 600, 150, 30);
        add(backBtn);

        backBtn.addActionListener(e -> {
            new PatientHomePage(patientId).setVisible(true);
            dispose();
        });

        payBtn.addActionListener(e -> {
            String billStatus = billStatusLabel.getText().split(":")[1].trim();
            boolean hasPrescriptions = !billDetailsArea.getText().equals("No prescriptions found.");
            boolean isUnpaid = billStatus.equalsIgnoreCase("unpaid");

            if (!hasPrescriptions) {
                JOptionPane.showMessageDialog(ViewBillsPage.this, "No prescription details available. Payment not possible.");
            } else if (!isUnpaid) {
                JOptionPane.showMessageDialog(ViewBillsPage.this, "Bill has already been paid.");
            } else {
                new PaymentPage(patientId, ViewBillsPage.this).setVisible(true);
                dispose();
            }
        });

        saveBtn.addActionListener(e -> saveBillToFile());

        loadBillDetails();
        setVisible(true);
    }

    private void loadBillDetails() {
        List<Prescription> prescriptions = service.getPrescriptionsForPatient(patientId);
        BigDecimal totalAmount = BigDecimal.ZERO;

        if (prescriptions.isEmpty()) {
            billDetailsArea.setText("No prescriptions found.");
            subtotalLabel.setText("Subtotal: $0.00");
            billingService.createOrUpdateBill(patientId, totalAmount);
        } else {
            StringBuilder billText = new StringBuilder();
            billText.append(String.format("%-20s %-10s %-10s %-15s %-10s %-10s\n",
                    "Medicine", "Dosage", "Quantity", "Issue Date", "Price ($)", "Total ($)"));
            billText.append("---------------------------------------------------------------\n");

            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

            for (Prescription p : prescriptions) {
                BigDecimal totalPrice = p.getMedicationPrice().multiply(new BigDecimal(p.getQuantity()));
                totalAmount = totalAmount.add(totalPrice);
                billText.append(String.format("%-20s %-10s %-10d %-15s $%-10.2f $%-10.2f\n",
                        p.getMedicineName(),
                        p.getDosage(),
                        p.getQuantity(),
                        p.getIssueDate() != null ? dateFormat.format(p.getIssueDate()) : "N/A",
                        p.getMedicationPrice(),
                        totalPrice));
            }

            billText.append("---------------------------------------------------------------\n");
            billText.append(String.format("Subtotal: $%.2f\n", totalAmount));
            billDetailsArea.setText(billText.toString());
            subtotalLabel.setText(String.format("Subtotal: $%.2f", totalAmount));

            billingService.createOrUpdateBill(patientId, totalAmount);
        }

        // Always get latest status from DB
        String status = billingService.getBillStatus(patientId);
        billStatusLabel.setText("Bill Status: " + status);
    }

    public void updateBillStatusToPaid() {
        billingService.updateBillStatusToPaid(patientId);
        billStatusLabel.setText("Bill Status: " + billingService.getBillStatus(patientId)); // Refresh from DB
    }

    private void saveBillToFile() {
        List<Prescription> prescriptions = service.getPrescriptionsForPatient(patientId);
        if (prescriptions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No prescriptions found. Nothing to save.");
            return;
        }

        StringBuilder billText = new StringBuilder();
        billText.append("Prescription Bill Details\n");
        billText.append("---------------------------------------------------------------\n");
        billText.append(String.format("%-20s %-10s %-10s %-15s %-10s %-10s\n",
                "Medicine", "Dosage", "Quantity", "Issue Date", "Price ($)", "Total ($)"));
        billText.append("---------------------------------------------------------------\n");

        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (Prescription p : prescriptions) {
            BigDecimal totalPrice = p.getMedicationPrice().multiply(new BigDecimal(p.getQuantity()));
            totalAmount = totalAmount.add(totalPrice);
            billText.append(String.format("%-20s %-10s %-10d %-15s $%-10.2f $%-10.2f\n",
                    p.getMedicineName(),
                    p.getDosage(),
                    p.getQuantity(),
                    p.getIssueDate() != null ? dateFormat.format(p.getIssueDate()) : "N/A",
                    p.getMedicationPrice(),
                    totalPrice));
        }

        billText.append("---------------------------------------------------------------\n");
        billText.append(String.format("Subtotal: $%.2f\n", totalAmount));
        billText.append(String.format("Bill Status: %s\n", billStatusLabel.getText().split(":")[1].trim()));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("bill_details.txt"))) {
            writer.write(billText.toString());
            JOptionPane.showMessageDialog(this, "Bill saved to file: bill_details.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving bill to file: " + e.getMessage());
        }
    }
}