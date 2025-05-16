package Final_Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ReturnBookPage extends BaseGUI {
    private JTable issuedBooksTable;
    private JButton returnButton, backButton;

    public ReturnBookPage() {
        super("Return Issued Books");
        setupUI();
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Return Issued Books", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        add(titleLabel, BorderLayout.NORTH);

        // Center panel for issued books
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel issuedLabel = new JLabel("Issued Books", JLabel.CENTER);
        issuedLabel.setFont(new Font("Arial", Font.BOLD, 24));
        centerPanel.add(issuedLabel, BorderLayout.NORTH);

        issuedBooksTable = new JTable();
        centerPanel.add(new JScrollPane(issuedBooksTable), BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // Bottom panel for buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        returnButton = new JButton("Return Selected Book");
        returnButton.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        returnButton.addActionListener(e -> returnSelectedBook());
        bottomPanel.add(returnButton);

        backButton = new JButton("Main Menu");
        backButton.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });
        bottomPanel.add(backButton);

        add(bottomPanel, BorderLayout.SOUTH);

        loadIssuedBooks();

        setVisible(true);
    }

    private void loadIssuedBooks() {
        String query = """
            SELECT b.Book_ID, b.Book_Title, b.Author, s.Std_name, t.Issue_Date, t.Return_Date
            FROM BooksInfo b
            JOIN Transaction_Info t ON b.Book_ID = t.Book_ID
            JOIN StudentsInfo s ON s.Std_ID = t.Std_ID
            WHERE b.Availability_Status = 'Issued'
        """;
        loadTable(query, issuedBooksTable);
    }

    private void loadTable(String query, JTable table) {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int colCount = metaData.getColumnCount();

            String[] columnNames = new String[colCount];
            for (int i = 1; i <= colCount; i++) {
                columnNames[i - 1] = metaData.getColumnLabel(i);
            }

            java.util.List<String[]> dataList = new java.util.ArrayList<>();
            while (rs.next()) {
                String[] row = new String[colCount];
                for (int i = 1; i <= colCount; i++) {
                    row[i - 1] = rs.getString(i);
                }
                dataList.add(row);
            }

            String[][] data = dataList.toArray(new String[0][]);
            table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames) {
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            });

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    private void returnSelectedBook() {
        int selectedRow = issuedBooksTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to return.");
            return;
        }

        String bookID = issuedBooksTable.getValueAt(selectedRow, 0).toString();

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Update book status to 'Available'
            String updateBookQuery = "UPDATE BooksInfo SET Availability_Status = 'Available' WHERE Book_ID = ?";
            try (PreparedStatement ps = conn.prepareStatement(updateBookQuery)) {
                ps.setString(1, bookID);
                ps.executeUpdate();
            }

            // Optionally delete transaction or mark as returned (depending on system logic)
            String deleteTransactionQuery = "DELETE FROM Transaction_Info WHERE Book_ID = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteTransactionQuery)) {
                ps.setString(1, bookID);
                ps.executeUpdate();
            }

            conn.commit();
            JOptionPane.showMessageDialog(this, "Book returned successfully.");
            loadIssuedBooks();  // Refresh table

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error returning book: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ReturnBookPage();
    }
}
