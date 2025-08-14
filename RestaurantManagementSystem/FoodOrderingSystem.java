import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.sql.Timestamp;

/**
 * Food Ordering System - Complete Application
 * Features: Login, Menu, Search, Table Booking, Order History, Payment
 */
public class FoodOrderingSystem extends JFrame {
    
    // Data structures
    private Map<String, String> users = new HashMap<>();
    private Map<String, MenuItem> menuItems = new HashMap<>();
    private List<Order> orders = new ArrayList<>();
    private List<TableBooking> bookings = new ArrayList<>();
    
    // UI Components
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> categoryCombo;
    private JTextArea menuArea;
    private JTextArea cartArea;
    private JTextArea orderHistoryArea;
    private JTextArea bookingHistoryArea;
    
    // Current user and cart
    private String currentUser = null;
    private Map<String, Integer> cart = new HashMap<>();
    private double cartTotal = 0.0;
    
    // Sample data
    private String[] categories = {"Biryani", "Pizzas", "Burgers", "Starters", "Main Course", "Desserts", "Beverages"};
    private String[] tableNumbers = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
    
    public FoodOrderingSystem() {
        initializeData();
        setupUI();
    }
    
    private void initializeData() {
        // Sample users
        users.put("admin", "admin123");
        users.put("john", "john123");
        users.put("sarah", "sarah123");
        
        // Sample menu items
        menuItems.put("Chicken Biryani", new MenuItem("Chicken Biryani", "Biryani", 280.0, "Aromatic chicken biryani"));
        menuItems.put("Mutton Biryani", new MenuItem("Mutton Biryani", "Biryani", 320.0, "Spicy mutton biryani"));
        menuItems.put("Veg Biryani", new MenuItem("Veg Biryani", "Biryani", 220.0, "Vegetarian biryani"));
        menuItems.put("Margherita Pizza", new MenuItem("Margherita Pizza", "Pizzas", 350.0, "Classic tomato and cheese pizza"));
        menuItems.put("Pepperoni Pizza", new MenuItem("Pepperoni Pizza", "Pizzas", 420.0, "Spicy pepperoni pizza"));
        menuItems.put("Chicken Burger", new MenuItem("Chicken Burger", "Burgers", 180.0, "Grilled chicken burger"));
        menuItems.put("Veg Burger", new MenuItem("Veg Burger", "Burgers", 150.0, "Vegetarian burger"));
        menuItems.put("Chicken 65", new MenuItem("Chicken 65", "Starters", 200.0, "Spicy chicken starter"));
        menuItems.put("Paneer Tikka", new MenuItem("Paneer Tikka", "Starters", 180.0, "Grilled paneer tikka"));
        menuItems.put("Butter Chicken", new MenuItem("Butter Chicken", "Main Course", 320.0, "Creamy butter chicken curry"));
        menuItems.put("Dal Makhani", new MenuItem("Dal Makhani", "Main Course", 180.0, "Creamy black lentil curry"));
        menuItems.put("Gulab Jamun", new MenuItem("Gulab Jamun", "Desserts", 100.0, "Sweet milk dumplings"));
        menuItems.put("Coca Cola", new MenuItem("Coca Cola", "Beverages", 60.0, "Refreshing cola drink"));
        menuItems.put("Lemonade", new MenuItem("Lemonade", "Beverages", 80.0, "Fresh lemonade"));
    }
    
    private void setupUI() {
        setTitle("🍽️ Food Ordering System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        // Create main panel with card layout
        JPanel mainPanel = new JPanel(new CardLayout());
        
        // Create different screens
        JPanel loginPanel = createLoginPanel();
        JPanel mainMenuPanel = createMainMenuPanel();
        JPanel menuPanel = createMenuPanel();
        JPanel searchPanel = createSearchPanel();
        JPanel bookingPanel = createBookingPanel();
        JPanel orderHistoryPanel = createOrderHistoryPanel();
        JPanel bookingHistoryPanel = createBookingHistoryPanel();
        
        // Add panels to main panel
        mainPanel.add(loginPanel, "login");
        mainPanel.add(mainMenuPanel, "mainMenu");
        mainPanel.add(menuPanel, "menu");
        mainPanel.add(searchPanel, "search");
        mainPanel.add(bookingPanel, "booking");
        mainPanel.add(orderHistoryPanel, "orderHistory");
        mainPanel.add(bookingHistoryPanel, "bookingHistory");
        
        setContentPane(mainPanel);
    }
    
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("🍽️ Food Ordering System - Login");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Login form
        JPanel loginForm = new JPanel(new GridBagLayout());
        loginForm.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        JLabel userLabel = new JLabel("👤 Username:");
        JLabel passLabel = new JLabel("🔒 Password:");
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        
        JButton loginButton = new JButton("🚀 Login");
        JButton registerButton = new JButton("📝 Register");
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0; loginForm.add(userLabel, gbc);
        gbc.gridx = 1; loginForm.add(usernameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; loginForm.add(passLabel, gbc);
        gbc.gridx = 1; loginForm.add(passwordField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        loginForm.add(loginButton, gbc);
        gbc.gridy = 3; loginForm.add(registerButton, gbc);
        
        // Event handlers
        loginButton.addActionListener(e -> handleLogin());
        registerButton.addActionListener(e -> handleRegister());
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(loginForm, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createMainMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("🍽️ Food Ordering System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JButton logoutButton = new JButton("🚪 Logout");
        logoutButton.addActionListener(e -> logout());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        // Menu buttons
        JPanel menuPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        JButton menuButton = createMenuButton("🍽️ View Menu & Order", e -> showMenu());
        JButton searchButton = createMenuButton("🔍 Search Items", e -> showSearch());
        JButton bookingButton = createMenuButton("📅 Book a Table", e -> showBooking());
        JButton orderHistoryButton = createMenuButton("📋 Order History", e -> showOrderHistory());
        JButton bookingHistoryButton = createMenuButton("📖 Booking History", e -> showBookingHistory());
        JButton helpButton = createMenuButton("❓ Help", e -> showHelp());
        
        menuPanel.add(menuButton);
        menuPanel.add(searchButton);
        menuPanel.add(bookingButton);
        menuPanel.add(orderHistoryButton);
        menuPanel.add(bookingHistoryButton);
        menuPanel.add(helpButton);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(menuPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JButton createMenuButton(String text, ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(255, 255, 255));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(222, 226, 230), 2),
            BorderFactory.createEmptyBorder(20, 15, 20, 15)
        ));
        button.addActionListener(action);
        return button;
    }
    
    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("🍽️ Menu & Order");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        
        JButton backButton = new JButton("🔙 Back to Main Menu");
        backButton.addActionListener(e -> showMainMenu());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(backButton, BorderLayout.EAST);
        
        // Main content
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        
        // Left panel - Menu
        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu"));
        
        // Category selection
        JPanel categoryPanel = new JPanel();
        categoryPanel.add(new JLabel("Select Category: "));
        categoryCombo = new JComboBox<>(categories);
        categoryCombo.addActionListener(e -> loadMenuItems());
        categoryPanel.add(categoryCombo);
        
        // Menu items area
        menuArea = new JTextArea();
        menuArea.setEditable(false);
        menuArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane menuScroll = new JScrollPane(menuArea);
        
        menuPanel.add(categoryPanel, BorderLayout.NORTH);
        menuPanel.add(menuScroll, BorderLayout.CENTER);
        
        // Right panel - Cart and Actions
        JPanel rightPanel = new JPanel(new BorderLayout());
        
        // Cart area
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setBorder(BorderFactory.createTitledBorder("Your Cart"));
        cartArea = new JTextArea();
        cartArea.setEditable(false);
        cartArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane cartScroll = new JScrollPane(cartArea);
        cartPanel.add(cartScroll, BorderLayout.CENTER);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        JButton addToCartButton = new JButton("➕ Add to Cart");
        JButton placeOrderButton = new JButton("🛒 Place Order");
        JButton clearCartButton = new JButton("🗑️ Clear Cart");
        JButton viewCartButton = new JButton("👁️ View Cart");
        
        addToCartButton.addActionListener(e -> addToCart());
        placeOrderButton.addActionListener(e -> placeOrder());
        clearCartButton.addActionListener(e -> clearCart());
        viewCartButton.addActionListener(e -> updateCartDisplay());
        
        actionPanel.add(addToCartButton);
        actionPanel.add(placeOrderButton);
        actionPanel.add(clearCartButton);
        actionPanel.add(viewCartButton);
        
        rightPanel.add(cartPanel, BorderLayout.CENTER);
        rightPanel.add(actionPanel, BorderLayout.SOUTH);
        
        splitPane.setLeftComponent(menuPanel);
        splitPane.setRightComponent(rightPanel);
        splitPane.setDividerLocation(500);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(splitPane, BorderLayout.CENTER);
        
        // Load initial menu
        loadMenuItems();
        
        return panel;
    }
    
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("🔍 Search Items");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        
        JButton backButton = new JButton("🔙 Back to Main Menu");
        backButton.addActionListener(e -> showMainMenu());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(backButton, BorderLayout.EAST);
        
        // Search form
        JPanel searchForm = new JPanel(new GridBagLayout());
        searchForm.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        JTextField searchField = new JTextField(30);
        JButton searchButton = new JButton("🔍 Search");
        JTextArea resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        JScrollPane resultsScroll = new JScrollPane(resultsArea);
        
        searchButton.addActionListener(e -> {
            String searchTerm = searchField.getText().toLowerCase();
            StringBuilder results = new StringBuilder();
            
            for (MenuItem item : menuItems.values()) {
                if (item.name.toLowerCase().contains(searchTerm) || 
                    item.description.toLowerCase().contains(searchTerm)) {
                    results.append(String.format("%s - ₹%.2f - %s\n", 
                        item.name, item.price, item.description));
                }
            }
            
            if (results.length() == 0) {
                results.append("No items found matching your search.");
            }
            
            resultsArea.setText(results.toString());
        });
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0; searchForm.add(new JLabel("Search Term:"), gbc);
        gbc.gridx = 1; searchForm.add(searchField, gbc);
        gbc.gridx = 2; searchForm.add(searchButton, gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 3; gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; gbc.weighty = 1.0; searchForm.add(resultsScroll, gbc);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(searchForm, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("📅 Book a Table");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        
        JButton backButton = new JButton("🔙 Back to Main Menu");
        backButton.addActionListener(e -> showMainMenu());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(backButton, BorderLayout.EAST);
        
        // Booking form
        JPanel bookingForm = new JPanel(new GridBagLayout());
        bookingForm.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        JComboBox<String> tableCombo = new JComboBox<>(tableNumbers);
        JTextField dateField = new JTextField(20);
        JTextField timeField = new JTextField(20);
        JTextField partySizeField = new JTextField(20);
        JButton bookButton = new JButton("📅 Book Table");
        
        // Set default values
        dateField.setText("2024-01-15");
        timeField.setText("18:00");
        partySizeField.setText("4");
        
        bookButton.addActionListener(e -> {
            String table = (String) tableCombo.getSelectedItem();
            String date = dateField.getText();
            String time = timeField.getText();
            String partySize = partySizeField.getText();
            
            TableBooking booking = new TableBooking(currentUser, table, date, time, partySize);
            bookings.add(booking);
            
            JOptionPane.showMessageDialog(this, 
                "Table " + table + " booked successfully for " + date + " at " + time + 
                " for " + partySize + " people!", 
                "Booking Confirmed", 
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0; bookingForm.add(new JLabel("Table Number:"), gbc);
        gbc.gridx = 1; bookingForm.add(tableCombo, gbc);
        gbc.gridx = 0; gbc.gridy = 1; bookingForm.add(new JLabel("Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1; bookingForm.add(dateField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; bookingForm.add(new JLabel("Time (HH:MM):"), gbc);
        gbc.gridx = 1; bookingForm.add(timeField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; bookingForm.add(new JLabel("Party Size:"), gbc);
        gbc.gridx = 1; bookingForm.add(partySizeField, gbc);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        bookingForm.add(bookButton, gbc);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(bookingForm, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createOrderHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("📋 Order History");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        
        JButton backButton = new JButton("🔙 Back to Main Menu");
        backButton.addActionListener(e -> showMainMenu());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(backButton, BorderLayout.EAST);
        
        // Order history area
        orderHistoryArea = new JTextArea();
        orderHistoryArea.setEditable(false);
        orderHistoryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(orderHistoryArea);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBookingHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("📖 Booking History");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        
        JButton backButton = new JButton("🔙 Back to Main Menu");
        backButton.addActionListener(e -> showMainMenu());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(backButton, BorderLayout.EAST);
        
        // Booking history area
        bookingHistoryArea = new JTextArea();
        bookingHistoryArea.setEditable(false);
        bookingHistoryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(bookingHistoryArea);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    // Event handlers
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password!", 
                                       "Login Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (users.containsKey(username) && users.get(username).equals(password)) {
            currentUser = username;
            JOptionPane.showMessageDialog(this, "Login successful! Welcome, " + username, 
                                       "Success", JOptionPane.INFORMATION_MESSAGE);
            showMainMenu();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", 
                                       "Login Error", JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
        }
    }
    
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password!", 
                                       "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (users.containsKey(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists.", 
                                       "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        users.put(username, password);
        JOptionPane.showMessageDialog(this, "Registration successful! You can now login.", 
                                   "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void logout() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", 
                                                 "Logout", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            currentUser = null;
            cart.clear();
            cartTotal = 0.0;
            showLogin();
        }
    }
    
    private void loadMenuItems() {
        String selectedCategory = (String) categoryCombo.getSelectedItem();
        StringBuilder menuText = new StringBuilder();
        menuText.append("Menu Items in ").append(selectedCategory).append(":\n\n");
        
        for (MenuItem item : menuItems.values()) {
            if (item.category.equals(selectedCategory)) {
                menuText.append(String.format("%s - ₹%.2f\n%s\n\n", 
                    item.name, item.price, item.description));
            }
        }
        
        menuArea.setText(menuText.toString());
    }
    
    private void addToCart() {
        String selectedCategory = (String) categoryCombo.getSelectedItem();
        String itemName = JOptionPane.showInputDialog(this, 
            "Enter the name of the item to add to cart:");
        
        if (itemName != null && !itemName.trim().isEmpty()) {
            MenuItem item = menuItems.get(itemName);
            if (item != null) {
                String quantityStr = JOptionPane.showInputDialog(this, 
                    "Enter quantity for " + itemName + ":");
                try {
                    int quantity = Integer.parseInt(quantityStr);
                    cart.put(itemName, cart.getOrDefault(itemName, 0) + quantity);
                    cartTotal += item.price * quantity;
                    updateCartDisplay();
                    JOptionPane.showMessageDialog(this, 
                        quantity + "x " + itemName + " added to cart!", 
                        "Added to Cart", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid quantity.", 
                                               "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Item not found.", 
                                           "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void updateCartDisplay() {
        StringBuilder cartText = new StringBuilder();
        cartText.append("Your Cart:\n\n");
        
        if (cart.isEmpty()) {
            cartText.append("Cart is empty.\n");
        } else {
            for (Map.Entry<String, Integer> entry : cart.entrySet()) {
                MenuItem item = menuItems.get(entry.getKey());
                if (item != null) {
                    cartText.append(String.format("%s x%d - ₹%.2f\n", 
                        entry.getKey(), entry.getValue(), item.price * entry.getValue()));
                }
            }
            cartText.append("\nTotal: ₹").append(String.format("%.2f", cartTotal));
        }
        
        cartArea.setText(cartText.toString());
    }
    
    private void clearCart() {
        cart.clear();
        cartTotal = 0.0;
        updateCartDisplay();
        JOptionPane.showMessageDialog(this, "Cart cleared!", 
                                   "Cart Cleared", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void placeOrder() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty!", 
                                       "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String tableNumber = JOptionPane.showInputDialog(this, 
            "Enter table number (1-10) for dine-in, or leave empty for takeaway:");
        
        String[] paymentMethods = {"Cash", "Card", "UPI", "Online"};
        String paymentMethod = (String) JOptionPane.showInputDialog(this, 
            "Select payment method:", "Payment Method", 
            JOptionPane.QUESTION_MESSAGE, null, paymentMethods, paymentMethods[0]);
        
        if (paymentMethod != null) {
            Order order = new Order(currentUser, tableNumber, cartTotal, paymentMethod);
            orders.add(order);
            
            JOptionPane.showMessageDialog(this, 
                "Order placed successfully!\nOrder ID: " + order.orderId + 
                "\nTotal: ₹" + String.format("%.2f", cartTotal) + 
                "\nPayment Method: " + paymentMethod, 
                "Order Confirmed", JOptionPane.INFORMATION_MESSAGE);
            
            cart.clear();
            cartTotal = 0.0;
            updateCartDisplay();
        }
    }
    
    private void showMainMenu() {
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "mainMenu");
    }
    
    private void showMenu() {
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "menu");
    }
    
    private void showSearch() {
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "search");
    }
    
    private void showBooking() {
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "booking");
    }
    
    private void showOrderHistory() {
        StringBuilder history = new StringBuilder();
        history.append("Order History for ").append(currentUser).append(":\n\n");
        
        if (orders.isEmpty()) {
            history.append("No orders found.\n");
        } else {
            for (Order order : orders) {
                if (order.username.equals(currentUser)) {
                    history.append(String.format("Order #%d - ₹%.2f - %s - %s\n", 
                        order.orderId, order.total, order.paymentMethod, order.date));
                }
            }
        }
        
        orderHistoryArea.setText(history.toString());
        
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "orderHistory");
    }
    
    private void showBookingHistory() {
        StringBuilder history = new StringBuilder();
        history.append("Booking History for ").append(currentUser).append(":\n\n");
        
        if (bookings.isEmpty()) {
            history.append("No bookings found.\n");
        } else {
            for (TableBooking booking : bookings) {
                if (booking.username.equals(currentUser)) {
                    history.append(String.format("Table %s - %s at %s - %s people\n", 
                        booking.tableNumber, booking.date, booking.time, booking.partySize));
                }
            }
        }
        
        bookingHistoryArea.setText(history.toString());
        
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "bookingHistory");
    }
    
    private void showLogin() {
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "login");
        usernameField.setText("");
        passwordField.setText("");
    }
    
    private void showHelp() {
        String helpText = """
            🍽️ Food Ordering System - Help
            
            📋 Available Features:
            
            🍽️ View Menu & Order
            - Browse menu by categories
            - Add items to cart with quantities
            - Place orders with payment
            
            🔍 Search Items
            - Search for specific menu items
            - View item details and prices
            
            📅 Book a Table
            - Reserve tables for dining
            - Select date, time, and party size
            
            📋 Order History
            - View all your past orders
            - Check order status and details
            
            📖 Booking History
            - View your table reservations
            - Manage your bookings
            
            💡 Tips:
            - Use the search feature to find specific items quickly
            - Book tables in advance for busy times
            - Check order history for reordering favorites
            
            🆘 Sample Login Credentials:
            - Username: admin, Password: admin123
            - Username: john, Password: john123
            - Username: sarah, Password: sarah123
            """;
        
        JOptionPane.showMessageDialog(this, helpText, "Help", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Inner classes for data models
    static class MenuItem {
        String name, category, description;
        double price;
        
        MenuItem(String name, String category, double price, String description) {
            this.name = name;
            this.category = category;
            this.price = price;
            this.description = description;
        }
    }
    
    static class Order {
        static int nextId = 1;
        int orderId;
        String username, tableNumber, paymentMethod, date;
        double total;
        
        Order(String username, String tableNumber, double total, String paymentMethod) {
            this.orderId = nextId++;
            this.username = username;
            this.tableNumber = tableNumber;
            this.total = total;
            this.paymentMethod = paymentMethod;
            this.date = new Timestamp(System.currentTimeMillis()).toString();
        }
    }
    
    static class TableBooking {
        String username, tableNumber, date, time, partySize;
        
        TableBooking(String username, String tableNumber, String date, String time, String partySize) {
            this.username = username;
            this.tableNumber = tableNumber;
            this.date = date;
            this.time = time;
            this.partySize = partySize;
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FoodOrderingSystem().setVisible(true);
        });
    }
} 