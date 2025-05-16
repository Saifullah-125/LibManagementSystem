package Final_Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentInfoGUI extends BaseGUI {
    private JTextField idField, nameField, deptField, semField, yearField, phoneField;
    private JButton submitButton, backButton;

    public StudentInfoGUI() {
        super("Add Student");
        setupUI();
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Add New Student", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Field Definitions
        idField = createInputField();
        nameField = createInputField();
        deptField = createInputField();
        semField = createInputField();
        yearField = createInputField();
        phoneField = createInputField();

        addField(formPanel, gbc, 0, "Student ID:", idField);
        addField(formPanel, gbc, 1, "Name:", nameField);
        addField(formPanel, gbc, 2, "Department:", deptField);
        addField(formPanel, gbc, 3, "Semester:", semField);
        addField(formPanel, gbc, 4, "Year:", yearField);
        addField(formPanel, gbc, 5, "Phone Number:", phoneField);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));

        submitButton = new JButton("Add Student");
        submitButton.setFont(new Font("Arial", Font.BOLD, 20));
        submitButton.setFocusPainted(false);

        backButton = new JButton("Main Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 20));
        backButton.setFocusPainted(false);

        buttonPanel.add(submitButton);
        buttonPanel.add(backButton);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Actions
        submitButton.addActionListener(e -> insertStudent());
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        setVisible(true);
    }

    private JTextField createInputField() {
        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(250, 30));
        field.setFont(new Font("Arial", Font.PLAIN, 20));
        return field;
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int y, String labelText, JTextField field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(label, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    public void insertStudent() {
        try {
            int studentId = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String dept = deptField.getText().trim();
            int semester = Integer.parseInt(semField.getText().trim());
            int year = Integer.parseInt(yearField.getText().trim());
            int phone = Integer.parseInt(phoneField.getText().trim());

            Connection conn = DBConnection.getConnection();
            String query = "INSERT INTO StudentsInfo VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setInt(1, studentId);
            pst.setString(2, name);
            pst.setString(3, dept);
            pst.setInt(4, semester);
            pst.setInt(5, year);
            pst.setInt(6, phone);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Student added successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add student.");
            }

            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            e.printStackTrace();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values where required.");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        deptField.setText("");
        semField.setText("");
        yearField.setText("");
        phoneField.setText("");
    }

    public static void main(String[] args) {
        new StudentInfoGUI();
    }
}
