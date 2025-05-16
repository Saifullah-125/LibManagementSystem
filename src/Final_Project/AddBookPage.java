package Final_Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddBookPage extends BaseGUI {
    private JTextField bookIdField;
    private JTextField bookTitleField;
    private JTextField authorField;
    private JButton addBookButton;
    private JButton backButton;

    public AddBookPage() {
        super("Add Book");
        setupUI();
    }

    @Override
    public void setupUI() {
        setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Add New Book", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Form panel using GridBagLayout for alignment like LoginPage
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Book ID
        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        bookIdField = new JTextField();
        bookIdField.setPreferredSize(new Dimension(250, 30));
        bookIdField.setFont(new Font("Arial", Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(idLabel, gbc);

        gbc.gridx = 1;
        formPanel.add(bookIdField, gbc);

        // Book Title
        JLabel titleTextLabel = new JLabel("Book Title:");
        titleTextLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        bookTitleField = new JTextField();
        bookTitleField.setPreferredSize(new Dimension(250, 30));
        bookTitleField.setFont(new Font("Arial", Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(titleTextLabel, gbc);

        gbc.gridx = 1;
        formPanel.add(bookTitleField, gbc);

        // Author
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        authorField = new JTextField();
        authorField.setPreferredSize(new Dimension(250, 30));
        authorField.setFont(new Font("Arial", Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(authorLabel, gbc);

        gbc.gridx = 1;
        formPanel.add(authorField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 100, 20, 100));

        addBookButton = new JButton("Add Book");
        addBookButton.setFont(new Font("Arial", Font.BOLD, 20));
        addBookButton.setPreferredSize(new Dimension(150, 40));
        addBookButton.setFocusPainted(false);
        //addBookButton.setBackground(new Color(0, 123, 255));
        addBookButton.setForeground(Color.black);
        buttonPanel.add(addBookButton);

        backButton = new JButton("Main Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 20));
        backButton.setFocusPainted(false);
        //backButton.setBackground(new Color(108, 117, 125));
        backButton.setForeground(Color.black);
        buttonPanel.add(backButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        add(formPanel, BorderLayout.CENTER);

        //add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        addBookButton.addActionListener(e -> addBook());
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        setVisible(true);
    }

    private void addBook() {
        try {
            int bookId = Integer.parseInt(bookIdField.getText().trim());
            String bookTitle = bookTitleField.getText().trim();
            String author = authorField.getText().trim();

            Connection conn = DBConnection.getConnection();
            String query = "INSERT INTO BooksInfo (Book_ID, Book_Title, Author) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setInt(1, bookId);
            pst.setString(2, bookTitle);
            pst.setString(3, author);

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Book added successfully!");
                bookIdField.setText("");
                bookTitleField.setText("");
                authorField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add book.");
            }

            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            e.printStackTrace();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for Book ID.");
        }
    }

    public static void main(String[] args) {
        new AddBookPage();
    }
}