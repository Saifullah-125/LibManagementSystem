package Final_Project;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ViewBooksPage extends BaseGUI {
    private JTable booksTable;
    private JScrollPane scrollPane;
    private JButton backButton;

    public ViewBooksPage() {
        super("Books Info");
        setupUI();  // Setup the specific UI for this page
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        // Label for title
        JLabel titleLabel = new JLabel("Books in the Library", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
        add(titleLabel, BorderLayout.NORTH);

        // JTable to display books
        booksTable = new JTable();
        scrollPane = new JScrollPane(booksTable);
        add(scrollPane, BorderLayout.CENTER);

        // Back to main menu button
        JPanel bottomPanel = new JPanel();

        backButton = new JButton("Main Menu");
        backButton.setFont(new Font("Arial", Font.PLAIN, 20));
        backButton.addActionListener(e -> {
            dispose();          // close current window
            new Dashboard();    // open dashboard window
        });
        JPanel buttonPanel = new JPanel();
        //
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        loadBooks();

        setVisible(true);
    }

    // Load books from database and display them in JTable
    private void loadBooks() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM BooksInfo";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            // Get metadata to determine column count and names
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            // Column names
            String[] columnNames = new String[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                columnNames[i - 1] = metaData.getColumnName(i);
            }

            // Data rows
            java.util.List<String[]> rows = new java.util.ArrayList<>();
            while (rs.next()) {
                String[] row = new String[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getString(i);
                }
                rows.add(row);
            }

            // Convert list to array for JTable
            String[][] data = rows.toArray(new String[0][]);
            booksTable.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));

            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading books: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ViewBooksPage();  // Open the View Books screen
    }
}