//package Final_Project;
//
//import javax.swing.*;
//import java.awt.*;
//import java.sql.*;
//
//public class AvailableBooksPage extends BaseGUI {
//    private JTable availableTable;
//    private JButton backButton;
//
//    public AvailableBooksPage() {
//        super("Available Books");
//        setupUI();
//    }
//
//    @Override
//    public void setupUI() {
//        setLayout(new BorderLayout());
//
//        JLabel titleLabel = new JLabel("Available Books in Library", JLabel.CENTER);
//        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
//        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
//        add(titleLabel, BorderLayout.NORTH);
//
//        availableTable = new JTable();
//        add(new JScrollPane(availableTable), BorderLayout.CENTER);
//
//        backButton = new JButton("Main Menu");
//        backButton.setFont(new Font("Arial", Font.BOLD, 14));
//        backButton.addActionListener(e -> {
//            dispose();
//            new Dashboard();
//        });
//
//        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
//        bottomPanel.add(backButton);
//        add(bottomPanel, BorderLayout.SOUTH);
//
//        loadAvailableBooks();
//
//        setVisible(true);
//    }
//
//    private void loadAvailableBooks() {
//        String query = """
//            SELECT * FROM BooksInfo
//            WHERE Book_ID NOT IN (
//                SELECT Book_ID FROM Transaction_Info WHERE Availability_Status = 'Issued'
//            )
//        """;
//
//        try (Connection conn = DBConnection.getConnection();
//             Statement stmt = conn.createStatement();
//             ResultSet rs = stmt.executeQuery(query)) {
//
//            ResultSetMetaData metaData = rs.getMetaData();
//            int columnCount = metaData.getColumnCount();
//
//            String[] columnNames = new String[columnCount];
//            for (int i = 1; i <= columnCount; i++) {
//                columnNames[i - 1] = metaData.getColumnName(i);
//            }
//
//            java.util.List<String[]> rows = new java.util.ArrayList<>();
//            while (rs.next()) {
//                String[] row = new String[columnCount];
//                for (int i = 1; i <= columnCount; i++) {
//                    row[i - 1] = rs.getString(i);
//                }
//                rows.add(row);
//            }
//
//            String[][] data = rows.toArray(new String[0][]);
//            availableTable.setModel(new javax.swing.table.DefaultTableModel(data, columnNames) {
//                public boolean isCellEditable(int row, int col) {
//                    return false;
//                }
//            });
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Error loading available books: " + e.getMessage());
//        }
//    }
//
//    public static void main(String[] args) {
//        new AvailableBooksPage();
//    }
//}
