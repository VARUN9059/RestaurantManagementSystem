import javax.swing.*;
import java.awt.*;

public class TestApp extends JFrame {
    
    public TestApp() {
        setTitle("Restaurant Management System - Test");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        JLabel titleLabel = new JLabel("Restaurant Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel);
        
        // Content panel
        JPanel contentPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Login section
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBorder(BorderFactory.createTitledBorder("Login"));
        
        JTextField usernameField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);
        JButton loginButton = new JButton("Login");
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0; loginPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; loginPanel.add(usernameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; loginPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; loginPanel.add(passwordField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; loginPanel.add(loginButton, gbc);
        
        // Menu section
        JPanel menuPanel = new JPanel();
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu Categories"));
        String[] categories = {"Biryani", "Cakes", "Cool Drinks", "Pizzas", "Burgers"};
        JComboBox<String> categoryCombo = new JComboBox<>(categories);
        menuPanel.add(new JLabel("Select Category: "));
        menuPanel.add(categoryCombo);
        
        // Action section
        JPanel actionPanel = new JPanel();
        actionPanel.setBorder(BorderFactory.createTitledBorder("Actions"));
        JButton orderButton = new JButton("Place Order");
        JButton bookButton = new JButton("Book Table");
        JButton searchButton = new JButton("Search Items");
        actionPanel.add(orderButton);
        actionPanel.add(bookButton);
        actionPanel.add(searchButton);
        
        // Add event listeners
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            if (!username.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Welcome, " + username + "!\nLogin successful!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a username!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        orderButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, 
                "Order functionality would be implemented here!", 
                "Place Order", JOptionPane.INFORMATION_MESSAGE);
        });
        
        bookButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, 
                "Table booking functionality would be implemented here!", 
                "Book Table", JOptionPane.INFORMATION_MESSAGE);
        });
        
        searchButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, 
                "Search functionality would be implemented here!", 
                "Search Items", JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Add panels to content
        contentPanel.add(loginPanel);
        contentPanel.add(menuPanel);
        contentPanel.add(actionPanel);
        
        // Add to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TestApp().setVisible(true);
        });
    }
} 