import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LibraryManagementGUI extends JFrame implements ActionListener {

    String bookId = "", bookName = "";
    boolean isIssued = false;

    JPanel topPanel, mainPanel;
    JTextArea output;
    JTextField idField, nameField, memberField;
    JButton addBookBtn, issueBookBtn, returnBookBtn, statusBtn;

    public LibraryManagementGUI() {

        setTitle("Library Management System");
        setSize(850, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(253, 253, 248));

        topPanel = new JPanel();
        topPanel.setBackground(new Color(85, 107, 47));
        topPanel.setPreferredSize(new Dimension(850, 90));
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 25));

        JLabel titleLabel = new JLabel("LIBRARY MANAGEMENT SYSTEM", SwingConstants.CENTER);
        titleLabel.setForeground(new Color(255, 255, 240));
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 28));
        topPanel.add(titleLabel);

        add(topPanel, BorderLayout.NORTH);

        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(253, 253, 248));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(18, 20, 18, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JPanel libPanel = new JPanel(new GridBagLayout());
        libPanel.setBackground(new Color(255, 253, 245));
        libPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(128, 160, 71), 3),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints panelGbc = new GridBagConstraints();
        panelGbc.insets = new Insets(15, 25, 15, 25);
        panelGbc.fill = GridBagConstraints.HORIZONTAL;
        panelGbc.weightx = 1;

        JLabel libTitle = new JLabel("Book Management", SwingConstants.CENTER);
        libTitle.setFont(new Font("Georgia", Font.BOLD, 24));
        libTitle.setForeground(new Color(85, 107, 47));
        panelGbc.gridx = 0; panelGbc.gridy = 0; panelGbc.gridwidth = 2;
        libPanel.add(libTitle, panelGbc);

        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        idLabel.setForeground(new Color(85, 107, 47));
        panelGbc.gridx = 0; panelGbc.gridy = 1; panelGbc.gridwidth = 1;
        libPanel.add(idLabel, panelGbc);

        panelGbc.gridx = 1;
        idField = createStyledTextField("Enter book ID");
        libPanel.add(idField, panelGbc);

        JLabel nameLabel = new JLabel("Book Title:");
        nameLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        nameLabel.setForeground(new Color(85, 107, 47));
        panelGbc.gridx = 0; panelGbc.gridy = 2;
        libPanel.add(nameLabel, panelGbc);

        panelGbc.gridx = 1;
        nameField = createStyledTextField("Enter book title");
        libPanel.add(nameField, panelGbc);

        JLabel memberLabel = new JLabel("Member Name:");
        memberLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        memberLabel.setForeground(new Color(85, 107, 47));
        panelGbc.gridx = 0; panelGbc.gridy = 3;
        libPanel.add(memberLabel, panelGbc);

        panelGbc.gridx = 1;
        memberField = createStyledTextField("Enter member name");
        libPanel.add(memberField, panelGbc);

        panelGbc.gridx = 0; panelGbc.gridy = 4; panelGbc.gridwidth = 2;
        panelGbc.insets = new Insets(25, 25, 25, 25);

        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        btnPanel.setBackground(new Color(255, 253, 245));

        addBookBtn = makeStyledButton("Add Book");
        issueBookBtn = makeStyledButton("Issue Book");
        returnBookBtn = makeStyledButton("Return Book");
        statusBtn = makeStyledButton("Check Book Status");

        btnPanel.add(addBookBtn);
        btnPanel.add(issueBookBtn);
        btnPanel.add(returnBookBtn);
        btnPanel.add(statusBtn);

        libPanel.add(btnPanel, panelGbc);

        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(libPanel, gbc);

        add(mainPanel, BorderLayout.CENTER);

        output = new JTextArea(10, 70);
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setFont(new Font("Consolas", Font.PLAIN, 16));
        output.setBackground(new Color(255, 253, 245));
        output.setForeground(new Color(85, 107, 47));

        output.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Activity Log"),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setPreferredSize(new Dimension(850, 200));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.SOUTH);

        addBookBtn.addActionListener(this);
        issueBookBtn.addActionListener(this);
        returnBookBtn.addActionListener(this);
        statusBtn.addActionListener(this);

        output.setText("Welcome to Library Management System.\nAdd a book to begin.");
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

        if (e.getSource() == addBookBtn) {
            bookId = idField.getText().trim();
            bookName = nameField.getText().trim();

            if (bookId.isEmpty() || bookName.isEmpty()) {
                output.setText("Error: Enter valid book details.");
                return;
            }

            isIssued = false;

            output.setText(
                "Book Added\n" +
                "ID: " + bookId + "\n" +
                "Title: " + bookName + "\n" +
                "Status: Available"
            );

            clearInputs();
        }

        else if (e.getSource() == issueBookBtn) {
            if (bookId.isEmpty()) {
                output.setText("Add a book first.");
                return;
            }

            if (isIssued) {
                output.setText("Book is already issued.");
                return;
            }

            String member = memberField.getText().trim();
            if (member.isEmpty()) {
                output.setText("Enter member name.");
                return;
            }

            isIssued = true;

            output.setText(
                "Book Issued\n" +
                "Title: " + bookName + "\n" +
                "Issued To: " + member
            );
        }

        else if (e.getSource() == returnBookBtn) {
            if (!isIssued) {
                output.setText("Book is not issued.");
                return;
            }

            isIssued = false;

            output.setText(
                "Book Returned\n" +
                "Title: " + bookName
            );
        }

        else if (e.getSource() == statusBtn) {
            if (bookId.isEmpty()) {
                output.setText("No book data available.");
                return;
            }

            output.setText(
                "Book Status\n" +
                "ID: " + bookId + "\n" +
                "Title: " + bookName + "\n" +
                "Status: " + (isIssued ? "Issued" : "Available")
            );
        }
    }

    private void clearInputs() {
        idField.setText("");
        nameField.setText("");
        memberField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryManagementGUI());
    }
}
