package Final_Project;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends BaseGUI {
    private JButton addBookBtn;
    private JButton viewBookBtn;
    private JButton studentInfoBtn;
    private JButton issuedBookBtn;
    private JButton addStudentButton;
    private JButton transactionDetailsButton;
    private JButton returnBookButton; // 🔹 New Return Book button

    public Dashboard() {
        super("Library Management System");
        setupUI();
    }

    @Override
    public void setupUI() {
        JLabel welcomeLabel = new JLabel("LIBRARY MANAGEMENT SYSTEM", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Bahnschrift Condensed", Font.BOLD, 26));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(40, 100, 20, 100));
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 100, 20, 100));

        // Initialize buttons
        addBookBtn = new JButton("Add Book");
        viewBookBtn = new JButton("Books Info");
        issuedBookBtn = new JButton("Issue Books");
        studentInfoBtn = new JButton("Add Student");
        addStudentButton = new JButton("Students Info");
        transactionDetailsButton = new JButton("Transaction Details");
        returnBookButton = new JButton("Return Book"); // 🔹 Initialize new button

        Dimension buttonSize = new Dimension(300, 50);
        JButton[] buttons = {
                addBookBtn, viewBookBtn, issuedBookBtn,
                studentInfoBtn, addStudentButton,
                transactionDetailsButton, returnBookButton // 🔹 Add to array
        };

        for (JButton button : buttons) {
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setPreferredSize(buttonSize);
            button.setMaximumSize(buttonSize);
            button.setMinimumSize(buttonSize);
            button.setFocusable(false);
            buttonPanel.add(button);
            buttonPanel.add(Box.createVerticalStrut(10));
            button.setFont(new Font("Arial", Font.BOLD, 20));

        }

        add(buttonPanel, BorderLayout.CENTER);

        // Button Actions
        addBookBtn.addActionListener(e -> openAddBookPage());
        viewBookBtn.addActionListener(e -> openViewBooksPage());
        issuedBookBtn.addActionListener(e -> openIssueBookPage());
        studentInfoBtn.addActionListener(e -> viewStudentInfo());
        addStudentButton.addActionListener(e -> viewStudents());
        transactionDetailsButton.addActionListener(e -> openTransactionDetailsPage());
        returnBookButton.addActionListener(e -> openReturnBookPage()); // 🔹 Button Action

        setVisible(true);
    }

    private void openAddBookPage() {
        dispose();
        new AddBookPage();
    }

    private void openViewBooksPage() {
        dispose();
        new ViewBooksPage();
    }

    private void viewStudentInfo() {
        dispose();
        new StudentInfoGUI();
    }

    private void openIssueBookPage() {
        dispose();
        new IssueBookPage();
    }

    private void viewStudents() {
        dispose();
        new ViewStudentsPage();
    }

    private void openTransactionDetailsPage() {
        dispose();
        new TransactionDetailsPage();
    }

    private void openReturnBookPage() {
        dispose();
        new ReturnBookPage(); // 🔹 Launch ReturnBookPage
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
