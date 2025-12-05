import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BankManagementGUI extends JFrame implements ActionListener {

    // ---------- BANK VARIABLES ----------
    String accNo = "", accName = "";
    double balance = 0;
    boolean accCreated = false;

    // UI Components
    JPanel topPanel, mainPanel;
    JTextArea output;
    JButton createAccBtn, depositBtn, withdrawBtn, checkBalBtn;
    JTextField accNoField, nameField, amtField;

    public BankManagementGUI() {
        setTitle("Bank Management System");
        setSize(850, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // --------- BACKGROUND ---------
        getContentPane().setBackground(new Color(253, 253, 248));

        // --------- HEADER ---------
        topPanel = new JPanel();
        topPanel.setBackground(new Color(85, 107, 47));
        topPanel.setPreferredSize(new Dimension(850, 90));
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 25));

        JLabel titleLabel = new JLabel("BANK MANAGEMENT SYSTEM", SwingConstants.CENTER);
        titleLabel.setForeground(new Color(255, 255, 240));
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 28));
        topPanel.add(titleLabel);

        add(topPanel, BorderLayout.NORTH);

        // --------- MAIN CONTENT PANEL ---------
        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(253, 253, 248));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(18, 20, 18, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // --------- BANK PANEL ---------
        JPanel bankPanel = new JPanel(new GridBagLayout());
        bankPanel.setBackground(new Color(255, 253, 245));
        bankPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(128, 160, 71), 3),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints panelGbc = new GridBagConstraints();
        panelGbc.insets = new Insets(15, 25, 15, 25);
        panelGbc.fill = GridBagConstraints.HORIZONTAL;
        panelGbc.weightx = 1;

        // Title
        JLabel bankTitle = new JLabel("Account Management", SwingConstants.CENTER);
        bankTitle.setFont(new Font("Georgia", Font.BOLD, 24));
        bankTitle.setForeground(new Color(85, 107, 47));
        panelGbc.gridx = 0; panelGbc.gridy = 0; panelGbc.gridwidth = 2;
        bankPanel.add(bankTitle, panelGbc);

        // Account Number
        JLabel accLabel = new JLabel("Account Number:");
        accLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        accLabel.setForeground(new Color(85, 107, 47));
        panelGbc.gridx = 0; panelGbc.gridy = 1; panelGbc.gridwidth = 1;
        bankPanel.add(accLabel, panelGbc);

        panelGbc.gridx = 1;
        accNoField = createStyledTextField("Enter account number");
        bankPanel.add(accNoField, panelGbc);

        // Name
        JLabel nameLabel = new JLabel("Customer Name:");
        nameLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        nameLabel.setForeground(new Color(85, 107, 47));
        panelGbc.gridx = 0; panelGbc.gridy = 2;
        bankPanel.add(nameLabel, panelGbc);

        panelGbc.gridx = 1;
        nameField = createStyledTextField("Enter full name");
        bankPanel.add(nameField, panelGbc);

        // Amount
        JLabel amtLabel = new JLabel("Amount (INR):");
        amtLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        amtLabel.setForeground(new Color(85, 107, 47));
        panelGbc.gridx = 0; panelGbc.gridy = 3;
        bankPanel.add(amtLabel, panelGbc);

        panelGbc.gridx = 1;
        amtField = createStyledTextField("Enter amount");
        bankPanel.add(amtField, panelGbc);

        // Buttons
        panelGbc.gridx = 0; panelGbc.gridy = 4; panelGbc.gridwidth = 2;
        panelGbc.insets = new Insets(25, 25, 25, 25);

        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        btnPanel.setBackground(new Color(255, 253, 245));

        createAccBtn = makeStyledButton("Create Account");
        depositBtn = makeStyledButton("Deposit");
        withdrawBtn = makeStyledButton("Withdraw");
        checkBalBtn = makeStyledButton("Check Balance");

        btnPanel.add(createAccBtn);
        btnPanel.add(depositBtn);
        btnPanel.add(withdrawBtn);
        btnPanel.add(checkBalBtn);

        bankPanel.add(btnPanel, panelGbc);

        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(bankPanel, gbc);

        add(mainPanel, BorderLayout.CENTER);

        // --------- OUTPUT PANEL ---------
        output = new JTextArea(10, 70);
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setFont(new Font("Consolas", Font.PLAIN, 16));
        output.setBackground(new Color(255, 253, 245));
        output.setForeground(new Color(85, 107, 47));

        output.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Transaction Log"),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setPreferredSize(new Dimension(850, 200));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.SOUTH);

        // Listeners
        createAccBtn.addActionListener(this);
        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        checkBalBtn.addActionListener(this);

        output.setText("Welcome to Bank Management System.\nCreate an account to get started.");
        setVisible(true);
    }

    private JTextField createStyledTextField(String hint) {
        JTextField tf = new JTextField(hint);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        tf.setForeground(Color.GRAY);
        tf.setCaretColor(new Color(85, 107, 47));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 180), 2),
            BorderFactory.createEmptyBorder(12, 18, 12, 18)
        ));
        setHint(tf, hint);
        return tf;
    }

    private void setHint(JTextField textField, String hint) {
        textField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(hint)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setForeground(Color.GRAY);
                    textField.setText(hint);
                }
            }
        });
    }

    private JButton makeStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(128, 160, 71));
        btn.setForeground(new Color(255, 255, 240));
        btn.setFont(new Font("Georgia", Font.BOLD, 16));
        btn.setBorder(BorderFactory.createEmptyBorder(18, 30, 18, 30));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(107, 142, 35));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(128, 160, 71));
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(85, 107, 47));
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(128, 160, 71));
            }
        });

        return btn;
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == createAccBtn) {
            accNo = accNoField.getText().trim();
            accName = nameField.getText().trim();

            if (accNo.isEmpty() || accName.isEmpty()) {
                output.setText("Error: Please enter valid account number and name.");
                return;
            }

            balance = 0;
            accCreated = true;

            output.setText(
                "Account Created Successfully\n" +
                "Name: " + accName + "\n" +
                "Account No: " + accNo + "\n" +
                "Initial Balance: 0.00"
            );
            clearInputs();
        }

        else if (e.getSource() == depositBtn) {
            if (!accCreated) {
                output.setText("Error: Create an account first.");
                return;
            }

            try {
                double amount = Double.parseDouble(amtField.getText().trim());
                if (amount <= 0) {
                    output.setText("Error: Enter a positive amount to deposit.");
                    return;
                }

                balance += amount;

                output.setText(
                    "Deposit Successful\n" +
                    "Deposited: " + String.format("%.2f", amount) + "\n" +
                    "New Balance: " + String.format("%.2f", balance)
                );

                amtField.setText("");

            } catch (NumberFormatException ex) {
                output.setText("Error: Invalid amount. Enter a number.");
            }
        }

        else if (e.getSource() == withdrawBtn) {
            if (!accCreated) {
                output.setText("Error: Create an account first.");
                return;
            }

            try {
                double amount = Double.parseDouble(amtField.getText().trim());

                if (amount <= 0) {
                    output.setText("Error: Enter a positive amount to withdraw.");
                    return;
                }

                if (amount <= balance) {
                    balance -= amount;

                    output.setText(
                        "Withdrawal Successful\n" +
                        "Withdrawn: " + String.format("%.2f", amount) + "\n" +
                        "New Balance: " + String.format("%.2f", balance)
                    );

                    amtField.setText("");

                } else {
                    output.setText(
                        "Insufficient Balance\n" +
                        "Current Balance: " + String.format("%.2f", balance) + "\n" +
                        "Requested: " + String.format("%.2f", amount)
                    );
                }

            } catch (NumberFormatException ex) {
                output.setText("Error: Invalid amount. Enter a number.");
            }
        }

        else if (e.getSource() == checkBalBtn) {
            if (!accCreated) {
                output.setText("Error: Create an account first.");
                return;
            }

            output.setText(
                "Account Summary\n" +
                "Name: " + accName + "\n" +
                "Account No: " + accNo + "\n" +
                "Available Balance: " + String.format("%.2f", balance)
            );
        }
    }

    private void clearInputs() {
        accNoField.setText("");
        nameField.setText("");
        amtField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankManagementGUI());
    }
}
