package Final_Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Date;
import com.toedter.calendar.JDateChooser;

public class IssueBookPage extends BaseGUI {
    private JComboBox<String> studentComboBox;
    private JComboBox<String> bookComboBox;
    private JButton issueButton;
    private JButton mainMenuButton;
    private JDateChooser issueDateChooser;
    private JDateChooser returnDateChooser;

    public IssueBookPage() {
        super("Issue Book");
        setupUI();
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Issue Book", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Student
        JLabel studentLabel = new JLabel("Select Student:");
        studentLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        studentComboBox = new JComboBox<>();
        studentComboBox.setFont(new Font("Arial", Font.PLAIN, 18));

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(studentLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(studentComboBox, gbc);

        // Row 1: Book
        JLabel bookLabel = new JLabel("Select Book:");
        bookLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        bookComboBox = new JComboBox<>();
        bookComboBox.setFont(new Font("Arial", Font.PLAIN, 18));

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(bookLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(bookComboBox, gbc);

        // Row 2: Issue Date
        JLabel issueDateLabel = new JLabel("Issue Date:");
        issueDateLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        issueDateChooser = new JDateChooser();
        issueDateChooser.setDateFormatString("yyyy-MM-dd");
        issueDateChooser.setDate(new Date());

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(issueDateLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(issueDateChooser, gbc);

        // Row 3: Return Date
        JLabel returnDateLabel = new JLabel("Return Date:");
        returnDateLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        returnDateChooser = new JDateChooser();
        returnDateChooser.setDateFormatString("yyyy-MM-dd");

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(returnDateLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(returnDateChooser, gbc);

        // Row 4: Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));

        issueButton = new JButton("Issue Book");
        mainMenuButton = new JButton("Main Menu");

        issueButton.setFont(new Font("Arial", Font.BOLD, 20));
        mainMenuButton.setFont(new Font("Arial", Font.BOLD, 20));

        buttonPanel.add(issueButton);
        buttonPanel.add(mainMenuButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        add(formPanel, BorderLayout.CENTER);

        loadStudents();
        loadBooks();

        issueButton.addActionListener(e -> issueBook());
        mainMenuButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        setVisible(true);
    }

    private void loadStudents() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT Std_ID, Std_name FROM StudentsInfo";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                studentComboBox.addItem(rs.getInt("Std_ID") + " - " + rs.getString("Std_name"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading students: " + e.getMessage());
        }
    }

    private void loadBooks() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT Book_ID, Book_Title FROM BooksInfo WHERE Availability_Status = 'Available'";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                bookComboBox.addItem(rs.getInt("Book_ID") + " - " + rs.getString("Book_Title"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading books: " + e.getMessage());
        }
    }

    private void issueBook() {
        String selectedStudent = (String) studentComboBox.getSelectedItem();
        String selectedBook = (String) bookComboBox.getSelectedItem();

        if (selectedStudent == null || selectedBook == null) {
            JOptionPane.showMessageDialog(this, "Please select both a student and a book.");
            return;
        }

        Date issueDate = issueDateChooser.getDate();
        Date returnDate = returnDateChooser.getDate();

        if (issueDate == null || returnDate == null) {
            JOptionPane.showMessageDialog(this, "Please select both issue and return dates.");
            return;
        }

        int studentId = Integer.parseInt(selectedStudent.split(" - ")[0]);
        int bookId = Integer.parseInt(selectedBook.split(" - ")[0]);

        try (Connection conn = DBConnection.getConnection()) {
            String checkQuery = "SELECT * FROM Transaction_Info WHERE Book_ID = ? AND Return_Date IS NULL";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setInt(1, bookId);
            ResultSet checkResult = checkStmt.executeQuery();

            if (checkResult.next()) {
                JOptionPane.showMessageDialog(this, "This book is already issued!");
                return;
            }

            String insertQuery = "INSERT INTO Transaction_Info (Std_ID, Book_ID, Issue_Date, Return_Date) VALUES (?, ?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
            insertStmt.setInt(1, studentId);
            insertStmt.setInt(2, bookId);
            insertStmt.setDate(3, new java.sql.Date(issueDate.getTime()));
            insertStmt.setDate(4, new java.sql.Date(returnDate.getTime()));

            int rows = insertStmt.executeUpdate();

            String updateBookStatusQuery = "UPDATE BooksInfo SET Availability_Status = 'Issued' WHERE Book_ID = ?";
            PreparedStatement updateStatusStmt = conn.prepareStatement(updateBookStatusQuery);
            updateStatusStmt.setInt(1, bookId);
            updateStatusStmt.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Book issued successfully!");
                loadBooks();
                issueDateChooser.setDate(new Date());
                returnDateChooser.setDate(null);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to issue book.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error issuing book: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new IssueBookPage();
    }
}
