package Final_Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class IssuedAndAvailableBooksPage extends BaseGUI {
    private JTable issuedBooksTable, availableBooksTable;
    private JButton backButton;

    public IssuedAndAvailableBooksPage() {
        super("Issued & Available Books");
        setupUI();
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Library Book Status", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        add(titleLabel, BorderLayout.NORTH);

        // Center Panel to hold tables
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Issued Books Table
        JPanel issuedPanel = new JPanel(new BorderLayout());
        JLabel issuedLabel = new JLabel("Issued Books", JLabel.CENTER);
        issuedLabel.setFont(new Font("Arial", Font.BOLD, 24));
        issuedPanel.add(issuedLabel, BorderLayout.NORTH);
        issuedBooksTable = new JTable();
        issuedPanel.add(new JScrollPane(issuedBooksTable), BorderLayout.CENTER);
        centerPanel.add(issuedPanel);

        // Available Books Table
        JPanel availablePanel = new JPanel(new BorderLayout());
        JLabel availableLabel = new JLabel("Available Books", JLabel.CENTER);
        availableLabel.setFont(new Font("Arial", Font.BOLD, 24));
        availablePanel.add(availableLabel, BorderLayout.NORTH);
        availableBooksTable = new JTable();
        availablePanel.add(new JScrollPane(availableBooksTable), BorderLayout.CENTER);
        centerPanel.add(availablePanel);

        add(centerPanel, BorderLayout.CENTER);

        // Back button
        backButton = new JButton("Main Menu");
        backButton.setFont(new Font("Arial", Font.PLAIN, 16));
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Load data
        loadIssuedBooks();
        loadAvailableBooks();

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

    private void loadAvailableBooks() {
        String query = """
            SELECT Book_ID, Book_Title, Author
            FROM BooksInfo
            WHERE Availability_Status = 'Available'
        """;

        loadTable(query, availableBooksTable);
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

    public static void main(String[] args) {
        new IssuedAndAvailableBooksPage();
    }
}
