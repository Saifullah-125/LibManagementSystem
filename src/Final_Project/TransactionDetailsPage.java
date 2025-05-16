package Final_Project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class TransactionDetailsPage extends BaseGUI {
    private JTable transactionTable;
    private JButton mainMenuButton;

    public TransactionDetailsPage() {
        super("Transaction Details");
        setupUI();
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Transaction Details", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Table
        transactionTable = new JTable();
        JScrollPane tableScrollPane = new JScrollPane(transactionTable);
        add(tableScrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        mainMenuButton = new JButton("Main Menu");
        mainMenuButton.setFont(new Font("Arial", Font.BOLD, 20));
        buttonPanel.add(mainMenuButton);
        add(buttonPanel, BorderLayout.SOUTH);

        mainMenuButton.addActionListener(e -> {
            dispose();
            new Dashboard(); // Navigate back to main menu
        });
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        loadTransactionData();

        setVisible(true);
    }

    private void loadTransactionData() {
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Student Name", "Book Title", "Issue Date", "Return Date"});

        try (Connection conn = DBConnection.getConnection()) {
            String query = """
                SELECT s.Std_name, b.Book_Title, t.Issue_Date, t.Return_Date
                FROM Transaction_Info t
                JOIN StudentsInfo s ON t.Std_ID = s.Std_ID
                JOIN BooksInfo b ON t.Book_ID = b.Book_ID
            """;

            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("Std_name"),
                    rs.getString("Book_Title"),
                    rs.getDate("Issue_Date"),
                    rs.getDate("Return_Date")
                });
            }

            transactionTable.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading transaction details: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new TransactionDetailsPage();
    }
}
