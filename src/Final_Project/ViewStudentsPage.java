package Final_Project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class ViewStudentsPage extends BaseGUI {
    private static final long serialVersionUID = 1L;
    private JTable studentsTable;
    private JScrollPane scrollPane;
    private JButton mainMenuButton;  // New button

    public ViewStudentsPage() {
        super("View Students Info");
        setupUI();  // Setup the specific UI for this page
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        // Label for title
        JLabel titleLabel = new JLabel("Students Information", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
        add(titleLabel, BorderLayout.NORTH);

        // JTable to display students info
        studentsTable = new JTable();
        scrollPane = new JScrollPane(studentsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Panel for bottom components like Main Menu button
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        // Create and add Main Menu button
        mainMenuButton = new JButton("Main Menu");
        mainMenuButton.setFont(new Font("Arial", Font.PLAIN, 20));
        bottomPanel.add(mainMenuButton);

        // Add ActionListener to navigate to Main Menu
        mainMenuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();  // Close current window
                new Dashboard();  // Open main menu page (adjust class name if different)
            }
        });

        add(bottomPanel, BorderLayout.SOUTH);

        loadStudents();

        setVisible(true);
    }

    // Load students from database and display them in JTable
    private void loadStudents() {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Library_Management_System", "root", "root"
            );
            String query = "SELECT * FROM StudentsInfo";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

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
            studentsTable.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));

            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading students: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ViewStudentsPage();  // Open the View Students Info screen
    }
}