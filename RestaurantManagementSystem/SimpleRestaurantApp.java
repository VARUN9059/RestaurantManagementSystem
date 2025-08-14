import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class SimpleRestaurantApp extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JTextField usernameField, passwordField;
    private JTextArea menuArea, orderArea;
    private JList<String> menuList, orderList;
    private DefaultListModel<String> menuListModel, orderListModel;
    private JLabel totalLabel;
    private double totalAmount = 0.0;
    private Map<String, Double> menuItems = new HashMap<>();
    private List<String> currentOrder = new ArrayList<>();
    private String currentUser = "";
    
    public SimpleRestaurantApp() {
        setTitle("Restaurant Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initializeMenuItems();
        setupUI();
    }
    
    private void initializeMenuItems() {
        menuItems.put("Margherita Pizza - $12.99", 12.99);
        menuItems.put("Pepperoni Pizza - $14.99", 14.99);
        menuItems.put("Chicken Burger - $9.99", 9.99);
        menuItems.put("Beef Burger - $11.99", 11.99);
        menuItems.put("Caesar Salad - $8.99", 8.99);
        menuItems.put("Greek Salad - $7.99", 7.99);
        menuItems.put("Pasta Carbonara - $13.99", 13.99);
        menuItems.put("Spaghetti Bolognese - $12.99", 12.99);
        menuItems.put("Chicken Wings - $10.99", 10.99);
        menuItems.put("French Fries - $4.99", 4.99);
        menuItems.put("Onion Rings - $5.99", 5.99);
        menuItems.put("Chocolate Cake - $6.99", 6.99);
        menuItems.put("Ice Cream - $3.99", 3.99);
        menuItems.put("Soft Drink - $2.99", 2.99);
        menuItems.put("Coffee - $3.49", 3.49);
    }
    
    private void setupUI() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Login Panel
        JPanel loginPanel = createLoginPanel();
        mainPanel.add(loginPanel, "LOGIN");
        
        // Main Menu Panel
        JPanel mainMenuPanel = createMainMenuPanel();
        mainPanel.add(mainMenuPanel, "MAIN_MENU");
        
        // Order Panel
        JPanel orderPanel = createOrderPanel();
        mainPanel.add(orderPanel, "ORDER");
        
        // Table Booking Panel
        JPanel bookingPanel = createBookingPanel();
        mainPanel.add(bookingPanel, "BOOKING");
        
        add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN");
    }
    
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel titleLabel = new JLabel("Restaurant Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(25, 25, 112));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        JLabel usernameLabel = new JLabel("Username:");
        usernameField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(usernameLabel, gbc);
        gbc.gridx = 1;
        panel.add(usernameField, gbc);
        
        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField(20);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(passwordLabel, gbc);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);
        
        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.addActionListener(e -> handleLogin());
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(loginButton, gbc);
        
        JButton registerButton = new JButton("Register");
        registerButton.setBackground(new Color(34, 139, 34));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.addActionListener(e -> handleRegister());
        gbc.gridy = 4;
        panel.add(registerButton, gbc);
        
        return panel;
    }
    
    private JPanel createMainMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));
        
        JLabel titleLabel = new JLabel("Welcome to Restaurant Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 40, 40));
        
        JButton orderButton = createMenuButton("Place Order", new Color(70, 130, 180));
        orderButton.addActionListener(e -> cardLayout.show(mainPanel, "ORDER"));
        
        JButton bookingButton = createMenuButton("Table Booking", new Color(34, 139, 34));
        bookingButton.addActionListener(e -> cardLayout.show(mainPanel, "BOOKING"));
        
        JButton logoutButton = createMenuButton("Logout", new Color(220, 20, 60));
        logoutButton.addActionListener(e -> logout());
        
        JButton exitButton = createMenuButton("Exit", new Color(128, 128, 128));
        exitButton.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(orderButton);
        buttonPanel.add(bookingButton);
        buttonPanel.add(logoutButton);
        buttonPanel.add(exitButton);
        
        panel.add(buttonPanel, BorderLayout.CENTER);
        return panel;
    }
    
    private JButton createMenuButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setPreferredSize(new Dimension(200, 80));
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        return button;
    }
    
    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));
        
        JLabel titleLabel = new JLabel("Menu & Order Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        
        // Left side - Menu
        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu Items"));
        
        menuListModel = new DefaultListModel<>();
        for (String item : menuItems.keySet()) {
            menuListModel.addElement(item);
        }
        menuList = new JList<>(menuListModel);
        menuList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane menuScrollPane = new JScrollPane(menuList);
        menuPanel.add(menuScrollPane, BorderLayout.CENTER);
        
        JButton addButton = new JButton("Add to Order");
        addButton.setBackground(new Color(34, 139, 34));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> addToOrder());
        menuPanel.add(addButton, BorderLayout.SOUTH);
        
        // Right side - Order
        JPanel orderPanel = new JPanel(new BorderLayout());
        orderPanel.setBorder(BorderFactory.createTitledBorder("Current Order"));
        
        orderListModel = new DefaultListModel<>();
        orderList = new JList<>(orderListModel);
        JScrollPane orderScrollPane = new JScrollPane(orderList);
        orderPanel.add(orderScrollPane, BorderLayout.CENTER);
        
        JPanel orderButtonPanel = new JPanel(new GridLayout(1, 3, 5, 5));
        JButton removeButton = new JButton("Remove");
        removeButton.setBackground(new Color(220, 20, 60));
        removeButton.setForeground(Color.WHITE);
        removeButton.addActionListener(e -> removeFromOrder());
        
        JButton clearButton = new JButton("Clear");
        clearButton.setBackground(new Color(255, 140, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.addActionListener(e -> clearOrder());
        
        JButton checkoutButton = new JButton("Checkout");
        checkoutButton.setBackground(new Color(70, 130, 180));
        checkoutButton.setForeground(Color.WHITE);
        checkoutButton.addActionListener(e -> checkout());
        
        orderButtonPanel.add(removeButton);
        orderButtonPanel.add(clearButton);
        orderButtonPanel.add(checkoutButton);
        
        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JPanel orderBottomPanel = new JPanel(new BorderLayout());
        orderBottomPanel.add(orderButtonPanel, BorderLayout.NORTH);
        orderBottomPanel.add(totalLabel, BorderLayout.SOUTH);
        orderPanel.add(orderBottomPanel, BorderLayout.SOUTH);
        
        splitPane.setLeftComponent(menuPanel);
        splitPane.setRightComponent(orderPanel);
        splitPane.setDividerLocation(400);
        
        panel.add(splitPane, BorderLayout.CENTER);
        
        JButton backButton = new JButton("Back to Main Menu");
        backButton.setBackground(new Color(128, 128, 128));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MAIN_MENU"));
        panel.add(backButton, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));
        
        JLabel titleLabel = new JLabel("Table Booking System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JPanel bookingFormPanel = new JPanel(new GridBagLayout());
        bookingFormPanel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = 0;
        bookingFormPanel.add(nameLabel, gbc);
        gbc.gridx = 1;
        bookingFormPanel.add(nameField, gbc);
        
        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = 1;
        bookingFormPanel.add(phoneLabel, gbc);
        gbc.gridx = 1;
        bookingFormPanel.add(phoneField, gbc);
        
        JLabel dateLabel = new JLabel("Date:");
        JTextField dateField = new JTextField(20);
        dateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        gbc.gridx = 0; gbc.gridy = 2;
        bookingFormPanel.add(dateLabel, gbc);
        gbc.gridx = 1;
        bookingFormPanel.add(dateField, gbc);
        
        JLabel timeLabel = new JLabel("Time:");
        String[] times = {"12:00", "12:30", "13:00", "13:30", "14:00", "14:30", 
                         "18:00", "18:30", "19:00", "19:30", "20:00", "20:30"};
        JComboBox<String> timeCombo = new JComboBox<>(times);
        gbc.gridx = 0; gbc.gridy = 3;
        bookingFormPanel.add(timeLabel, gbc);
        gbc.gridx = 1;
        bookingFormPanel.add(timeCombo, gbc);
        
        JLabel guestsLabel = new JLabel("Number of Guests:");
        String[] guestNumbers = {"1", "2", "3", "4", "5", "6", "7", "8"};
        JComboBox<String> guestsCombo = new JComboBox<>(guestNumbers);
        gbc.gridx = 0; gbc.gridy = 4;
        bookingFormPanel.add(guestsLabel, gbc);
        gbc.gridx = 1;
        bookingFormPanel.add(guestsCombo, gbc);
        
        JButton bookButton = new JButton("Book Table");
        bookButton.setBackground(new Color(34, 139, 34));
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Arial", Font.BOLD, 14));
        bookButton.addActionListener(e -> {
            String message = "Table booked successfully!\n" +
                           "Name: " + nameField.getText() + "\n" +
                           "Date: " + dateField.getText() + "\n" +
                           "Time: " + timeCombo.getSelectedItem() + "\n" +
                           "Guests: " + guestsCombo.getSelectedItem();
            JOptionPane.showMessageDialog(this, message, "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
        });
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        bookingFormPanel.add(bookButton, gbc);
        
        panel.add(bookingFormPanel, BorderLayout.CENTER);
        
        JButton backButton = new JButton("Back to Main Menu");
        backButton.setBackground(new Color(128, 128, 128));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MAIN_MENU"));
        panel.add(backButton, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password", 
                                        "Login Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Simple authentication (in real app, this would check against database)
        if (username.equals("admin") && password.equals("admin")) {
            currentUser = username;
            cardLayout.show(mainPanel, "MAIN_MENU");
            usernameField.setText("");
            passwordField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password", 
                                        "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void handleRegister() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password", 
                                        "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JOptionPane.showMessageDialog(this, "Registration successful! You can now login.", 
                                    "Registration", JOptionPane.INFORMATION_MESSAGE);
        usernameField.setText("");
        passwordField.setText("");
    }
    
    private void logout() {
        currentUser = "";
        totalAmount = 0.0;
        currentOrder.clear();
        orderListModel.clear();
        totalLabel.setText("Total: $0.00");
        cardLayout.show(mainPanel, "LOGIN");
    }
    
    private void addToOrder() {
        String selectedItem = menuList.getSelectedValue();
        if (selectedItem != null) {
            currentOrder.add(selectedItem);
            orderListModel.addElement(selectedItem);
            totalAmount += menuItems.get(selectedItem);
            totalLabel.setText(String.format("Total: $%.2f", totalAmount));
        }
    }
    
    private void removeFromOrder() {
        int selectedIndex = orderList.getSelectedIndex();
        if (selectedIndex != -1) {
            String removedItem = orderListModel.getElementAt(selectedIndex);
            totalAmount -= menuItems.get(removedItem);
            currentOrder.remove(selectedIndex);
            orderListModel.remove(selectedIndex);
            totalLabel.setText(String.format("Total: $%.2f", totalAmount));
        }
    }
    
    private void clearOrder() {
        currentOrder.clear();
        orderListModel.clear();
        totalAmount = 0.0;
        totalLabel.setText("Total: $0.00");
    }
    
    private void checkout() {
        if (currentOrder.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add items to your order first", 
                                        "Empty Order", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int choice = JOptionPane.showConfirmDialog(this, 
            "Total amount: $" + String.format("%.2f", totalAmount) + "\nProceed with payment?", 
            "Checkout", JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, 
                "Payment processed successfully!\nOrder completed.", 
                "Payment Successful", JOptionPane.INFORMATION_MESSAGE);
            clearOrder();
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new SimpleRestaurantApp().setVisible(true);
        });
    }
} 