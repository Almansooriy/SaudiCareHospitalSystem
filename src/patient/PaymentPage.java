package patient;

import services.BillingService;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class PaymentPage extends JFrame {

    private final int patientId;
    private final ViewBillsPage viewBillsPage;

    public PaymentPage(int patientId, ViewBillsPage viewBillsPage) {
        this.patientId = patientId;
        this.viewBillsPage = viewBillsPage;

        setTitle("Payment Details");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background
        JLabel backgroundLabel = new JLabel(new ImageIcon("./image/bg green 2.2.jpg"));
        backgroundLabel.setBounds(0, 0, 700, 500);
        add(backgroundLabel);

        // Logo
        JLabel logo = new JLabel(new ImageIcon("./image/logo.png"));
        logo.setBounds(185, 2, 250, 70);
        backgroundLabel.add(logo);

        // Title
        JLabel titleLabel = new JLabel("Enter Payment Details", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(200, 60, 300, 30);
        backgroundLabel.add(titleLabel);

        // Cardholder Name
        JLabel nameLabel = new JLabel("Cardholder Name:");
        nameLabel.setBounds(50, 100, 150, 25);
        nameLabel.setForeground(Color.BLACK);
        backgroundLabel.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(200, 100, 250, 25);
        backgroundLabel.add(nameField);

        // Card Number
        JLabel cardNumberLabel = new JLabel("Card Number:");
        cardNumberLabel.setBounds(50, 150, 150, 25);
        cardNumberLabel.setForeground(Color.BLACK);
        backgroundLabel.add(cardNumberLabel);

        JTextField cardNumberField = new JTextField();
        cardNumberField.setBounds(200, 150, 250, 25);
        backgroundLabel.add(cardNumberField);

        // Expiration Date
        JLabel expDateLabel = new JLabel("Expiration Date:");
        expDateLabel.setBounds(50, 200, 150, 25);
        expDateLabel.setForeground(Color.BLACK);
        backgroundLabel.add(expDateLabel);

        JTextField expDateField = new JTextField();
        expDateField.setBounds(200, 200, 250, 25);
        backgroundLabel.add(expDateField);

        // CVV
        JLabel cvvLabel = new JLabel("CVV:");
        cvvLabel.setBounds(50, 250, 150, 25);
        cvvLabel.setForeground(Color.BLACK);
        backgroundLabel.add(cvvLabel);

        JTextField cvvField = new JTextField();
        cvvField.setBounds(200, 250, 250, 25);
        backgroundLabel.add(cvvField);

        // Pay Button
        JButton payButton = new JButton("Pay");
        payButton.setBounds(250, 300, 150, 35);
        payButton.setFont(new Font("Arial", Font.BOLD, 16));
        payButton.setBackground(new Color(34, 139, 34));
        payButton.setForeground(Color.WHITE);
        backgroundLabel.add(payButton);

        // Back Button
        JButton backButton = new JButton("Back");
        backButton.setBounds(50, 300, 100, 35);
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBackground(new Color(255, 99, 71));
        backButton.setForeground(Color.BLACK);
        backgroundLabel.add(backButton);

        // Action Listener for Pay Button
       payButton.addActionListener(new java.awt.event.ActionListener() {
    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        // Validate fields
        String cardholderName = nameField.getText().trim();
        String cardNumber = cardNumberField.getText().trim();
        String expirationDate = expDateField.getText().trim();
        String cvv = cvvField.getText().trim();

        if (cardholderName.isEmpty() || cardNumber.isEmpty() || expirationDate.isEmpty() || cvv.isEmpty()) {
            JOptionPane.showMessageDialog(PaymentPage.this, "Please fill in all fields.");
            return;
        }

        // Simulate payment success
        boolean paymentSuccessful = true; // In real life, connect to a payment gateway

        if (paymentSuccessful) {
            BillingService service = new BillingService();
            service.updateBillStatusToPaid(patientId);  // Mark the bill as paid
            viewBillsPage.updateBillStatusToPaid();     // Refresh status on previous page

            JOptionPane.showMessageDialog(PaymentPage.this, "Payment successful.");
            new ViewBillsPage(patientId).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(PaymentPage.this, "Payment failed. Please try again.");
        }
    }
});


        // Back Button Action
        backButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                viewBillsPage.setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }
}
