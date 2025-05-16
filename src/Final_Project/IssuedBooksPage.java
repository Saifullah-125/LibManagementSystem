package Final_Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class IssuedBooksPage extends BaseGUI {
    private JTable issuedTable;
    private JButton backButton;

    public IssuedBooksPage() {
        super("Issued Books");
        setupUI();
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Currently Issued Books", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        issuedTable = new JTable();
        add(new JScrollPane(issuedTable), BorderLayout.CENTER);

        backButton = new JButton("Main Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 20));
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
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

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            String[] columnNames = new String[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                columnNames[i - 1] = metaData.getColumnName(i);
            }

            java.util.List<String[]> rows = new java.util.ArrayList<>();
            while (rs.next()) {
                String[] row = new String[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getString(i);
                }
                rows.add(row);
            }

            String[][] data = rows.toArray(new String[0][]);
            issuedTable.setModel(new javax.swing.table.DefaultTableModel(data, columnNames) {
                public boolean isCellEditable(int row, int col) {
                    return false;
                }
            });

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading issued books: " + e.getMessage());
        }
    }


    public static void main(String[] args) {
        new IssuedBooksPage();
    }
}
