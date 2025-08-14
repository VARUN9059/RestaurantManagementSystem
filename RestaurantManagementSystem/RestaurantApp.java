import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.io.*;
import java.nio.file.*;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

public class RestaurantApp extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> categoryCombo;
    private JTextArea menuArea;
    private JTextArea cartArea;
    private ArrayList<CartItem> cartItems = new ArrayList<>();
    private double totalAmount = 0.0;
    
    // User data storage
    private String currentUser = "";
    private Map<String, List<OrderHistory>> userOrders = new HashMap<>();
    private Map<String, List<BookingHistory>> userBookings = new HashMap<>();
    
    private java.util.List<String> allUsernames = new ArrayList<>();
    private java.util.List<String> allUserPass = new ArrayList<>();
    private JPopupMenu usernamePopup;
    private JList<String> suggestionList;

    public RestaurantApp() {
        setTitle("Restaurant Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        createGUI();
        loadAllUserData(); // Load existing user data on startup
    }
    
    private void createGUI() {
        // Main panel with card layout
        JPanel mainPanel = new JPanel(new CardLayout());
        
        // Login panel
        JPanel loginPanel = createLoginPanel();
        
        // Main menu panel
        JPanel menuPanel = createMenuPanel();
        
        // Add panels to main panel
        mainPanel.add(loginPanel, "login");
        mainPanel.add(menuPanel, "menu");
        
        setContentPane(mainPanel);
    }
    
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        JLabel titleLabel = new JLabel("Restaurant Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerPanel.add(titleLabel);
        
        // Login form
        JPanel loginForm = new JPanel(new GridBagLayout());
        loginForm.setBorder(BorderFactory.createTitledBorder("Login"));
        
        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");
        // Load saved usernames
        Path userFile = Paths.get("user_data/users.txt");
        try {
            java.util.List<String> savedUsernames = new ArrayList<>();
            if (Files.exists(userFile)) {
                List<String> lines = Files.readAllLines(userFile);
                for (String line : lines) {
                    String[] parts = line.split("\\|", 2);
                    if (parts.length == 2) savedUsernames.add(parts[0]);
                }
            }
            allUsernames.clear();
            allUsernames.addAll(savedUsernames);
            allUserPass.clear();
            try {
                java.util.List<String> savedPasswords = new ArrayList<>();
                for (String line : Files.exists(userFile) ? Files.readAllLines(userFile) : new ArrayList<String>()) {
                    String[] parts = line.split("\\|", 2);
                    if (parts.length == 2) savedPasswords.add(parts[1]);
                }
                for (int i = 0; i < savedUsernames.size(); i++) {
                    allUserPass.add(savedUsernames.get(i) + " | " + savedPasswords.get(i));
                }
            } catch (Exception ex) {
                // ignore
            }
        } catch (Exception ex) {
            // ignore
        }
        usernameField = new JTextField(20);
        // Remove all autocomplete popup code. Only keep the DocumentListener for auto-filling password.
        javax.swing.text.Document doc = usernameField.getDocument();
        doc.addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { checkUsername(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { checkUsername(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { checkUsername(); }
            private void checkUsername() {
                String entered = usernameField.getText();
                String savedPassword = getPasswordForUser(entered);
                if (savedPassword != null) {
                    passwordField.setText(savedPassword);
                } else {
                    passwordField.setText("");
                }
            }
        });
        passwordField = new JPasswordField(20);
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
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
        
        // Reviews area
        JPanel reviewsPanel = new JPanel(new BorderLayout());
        reviewsPanel.setBorder(BorderFactory.createTitledBorder("Recent Reviews"));
        JTextArea reviewsArea = new JTextArea();
        reviewsArea.setEditable(false);
        reviewsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        reviewsArea.setLineWrap(true);
        reviewsArea.setWrapStyleWord(true);
        JScrollPane reviewsScroll = new JScrollPane(reviewsArea);
        reviewsScroll.setPreferredSize(new Dimension(350, 100));
        // Load and display reviews
        java.util.List<String> reviews = loadRecentReviews(5);
        StringBuilder sb = new StringBuilder();
        for (String r : reviews) sb.append(r).append("\n\n");
        if (sb.length() == 0) sb.append("No reviews yet. Be the first to leave feedback!");
        reviewsArea.setText(sb.toString());
        reviewsPanel.add(reviewsScroll, BorderLayout.CENTER);
        
        // Remove the credsPanel and related code that displays saved usernames and passwords in the login panel.
        // Only keep the usernameCombo (JComboBox) for username suggestions.
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(loginForm, BorderLayout.CENTER);
        panel.add(reviewsPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Restaurant Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> logout());
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        // Main content
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        
        // Left panel - Menu
        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu"));
        
        // Category selection
        JPanel categoryPanel = new JPanel();
        categoryPanel.add(new JLabel("Select Category: "));
        String[] categories = {"Biryani", "Cakes", "Cool Drinks", "Pizzas", "Burgers", "Starters", "Main Course", "Desserts"};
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
        JPanel actionPanel = new JPanel(new GridLayout(7, 1, 5, 5));
        JButton addToCartButton = new JButton("Add to Cart");
        JButton removeItemButton = new JButton("Modify Cart");
        JButton placeOrderButton = new JButton("Place Order");
        JButton clearCartButton = new JButton("Clear Cart");
        JButton bookTableButton = new JButton("Book Table");
        JButton historyButton = new JButton("View History");
        JButton searchButton = new JButton("Search Items");
        
        addToCartButton.addActionListener(e -> addToCart());
        removeItemButton.addActionListener(e -> removeFromCart());
        placeOrderButton.addActionListener(e -> placeOrder());
        clearCartButton.addActionListener(e -> clearCart());
        bookTableButton.addActionListener(e -> bookTable());
        historyButton.addActionListener(e -> showHistory());
        searchButton.addActionListener(e -> searchItems());
        
        actionPanel.add(addToCartButton);
        actionPanel.add(removeItemButton);
        actionPanel.add(placeOrderButton);
        actionPanel.add(clearCartButton);
        actionPanel.add(bookTableButton);
        actionPanel.add(historyButton);
        actionPanel.add(searchButton);
        
        rightPanel.add(cartPanel, BorderLayout.CENTER);
        rightPanel.add(actionPanel, BorderLayout.SOUTH);
        
        splitPane.setLeftComponent(menuPanel);
        splitPane.setRightComponent(rightPanel);
        splitPane.setDividerLocation(400);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(splitPane, BorderLayout.CENTER);
        
        // Load initial menu
        loadMenuItems();
        
        return panel;
    }
    
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password!", 
                                       "Login Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if user exists
        if (userExists(username)) {
            String storedPassword = getPasswordForUser(username);
            if (!password.equals(storedPassword)) {
                JOptionPane.showMessageDialog(this, "Incorrect password for this username!", 
                                           "Login Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } else {
            // Save new user credentials
            saveUserCredentials(username, password);
        }
        
        // Store current user
        currentUser = username;
        
        // Load user data from file
        loadUserData(username);
        
        // Initialize user data if not exists
        if (!userOrders.containsKey(username)) {
            userOrders.put(username, new ArrayList<>());
        }
        if (!userBookings.containsKey(username)) {
            userBookings.put(username, new ArrayList<>());
        }
        
        JOptionPane.showMessageDialog(this, 
            "🎉 Login successful!\n\n" +
            "👋 Welcome back, " + username + "!\n\n" +
            "🍽️ Explore our delicious menu\n" +
            "📅 Book a table for your convenience\n" +
            "🛒 Order your favorite dishes\n\n" +
            "Enjoy your dining experience! 😊", 
            "Welcome", JOptionPane.INFORMATION_MESSAGE);
        
        // Switch to menu panel
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "menu");
    }
    
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password!", 
                                       "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (userExists(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists! Please choose another.", 
                                       "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        saveUserCredentials(username, password);
        
        JOptionPane.showMessageDialog(this, "Registration successful! You can now login.", 
                                   "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void logout() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", 
                                                 "Logout", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            // Save user data before logout
            if (!currentUser.isEmpty()) {
                saveUserData(currentUser);
            }
            
            CardLayout cl = (CardLayout) getContentPane().getLayout();
            cl.show(getContentPane(), "login");
            usernameField.setText("");
            passwordField.setText("");
            cartItems.clear();
            totalAmount = 0.0;
            updateCartDisplay();
            currentUser = ""; // Clear current user
        }
    }
    
    private void loadMenuItems() {
        String category = (String) categoryCombo.getSelectedItem();
        StringBuilder menuText = new StringBuilder();
        menuText.append("Menu Items for ").append(category).append(":\n");
        menuText.append("=".repeat(40)).append("\n\n");
        
        // Sample menu items for each category
        Map<String, String[]> menuItems = new HashMap<>();
        menuItems.put("Biryani", new String[]{
            "Chicken Biryani - ₹250", "Mutton Biryani - ₹300", "Veg Biryani - ₹200",
            "Egg Biryani - ₹220", "Paneer Biryani - ₹230", "Hyderabadi Biryani - ₹350"
        });
        menuItems.put("Cakes", new String[]{
            "Chocolate Cake - ₹150", "Vanilla Cake - ₹120", "Red Velvet - ₹180",
            "Black Forest Cake - ₹200", "Pineapple Cake - ₹140", "Butterscotch Cake - ₹160"
        });
        menuItems.put("Cool Drinks", new String[]{
            "Coca Cola - ₹50", "Pepsi - ₹50", "Sprite - ₹45", "Lemonade - ₹60",
            "Fanta - ₹55", "Mojito - ₹70", "Iced Tea - ₹65"
        });
        menuItems.put("Pizzas", new String[]{
            "Margherita - ₹300", "Pepperoni - ₹350", "Veg Supreme - ₹320",
            "Farmhouse - ₹340", "BBQ Chicken - ₹380", "Paneer Tikka Pizza - ₹330"
        });
        menuItems.put("Burgers", new String[]{
            "Chicken Burger - ₹150", "Veg Burger - ₹120", "Cheese Burger - ₹180",
            "Double Patty Burger - ₹220", "Aloo Tikki Burger - ₹130", "Grilled Chicken Burger - ₹200"
        });
        menuItems.put("Starters", new String[]{
            "Chicken 65 - ₹180", "Paneer Tikka - ₹160", "French Fries - ₹100",
            "Spring Rolls - ₹120", "Chilli Paneer - ₹170", "Fish Fingers - ₹210"
        });
        menuItems.put("Main Course", new String[]{
            "Butter Chicken - ₹280", "Dal Makhani - ₹150", "Paneer Butter Masala - ₹220",
            "Chicken Curry - ₹260", "Veg Kofta - ₹200", "Mutton Rogan Josh - ₹350"
        });
        menuItems.put("Desserts", new String[]{
            "Gulab Jamun - ₹80", "Rasmalai - ₹100", "Ice Cream - ₹120",
            "Brownie - ₹110", "Fruit Salad - ₹90", "Kheer - ₹95"
        });
        
        String[] items = menuItems.get(category);
        if (items != null) {
            for (String item : items) {
                menuText.append(item).append("\n");
            }
        }
        
        menuArea.setText(menuText.toString());
    }
    
    private void addToCart() {
        String category = (String) categoryCombo.getSelectedItem();
        
        // Get menu items for the selected category
        Map<String, String[]> menuItems = new HashMap<>();
        menuItems.put("Biryani", new String[]{
            "Chicken Biryani - ₹250", "Mutton Biryani - ₹300", "Veg Biryani - ₹200",
            "Egg Biryani - ₹220", "Paneer Biryani - ₹230", "Hyderabadi Biryani - ₹350"
        });
        menuItems.put("Cakes", new String[]{
            "Chocolate Cake - ₹150", "Vanilla Cake - ₹120", "Red Velvet - ₹180",
            "Black Forest Cake - ₹200", "Pineapple Cake - ₹140", "Butterscotch Cake - ₹160"
        });
        menuItems.put("Cool Drinks", new String[]{
            "Coca Cola - ₹50", "Pepsi - ₹50", "Sprite - ₹45", "Lemonade - ₹60",
            "Fanta - ₹55", "Mojito - ₹70", "Iced Tea - ₹65"
        });
        menuItems.put("Pizzas", new String[]{
            "Margherita - ₹300", "Pepperoni - ₹350", "Veg Supreme - ₹320",
            "Farmhouse - ₹340", "BBQ Chicken - ₹380", "Paneer Tikka Pizza - ₹330"
        });
        menuItems.put("Burgers", new String[]{
            "Chicken Burger - ₹150", "Veg Burger - ₹120", "Cheese Burger - ₹180",
            "Double Patty Burger - ₹220", "Aloo Tikki Burger - ₹130", "Grilled Chicken Burger - ₹200"
        });
        menuItems.put("Starters", new String[]{
            "Chicken 65 - ₹180", "Paneer Tikka - ₹160", "French Fries - ₹100",
            "Spring Rolls - ₹120", "Chilli Paneer - ₹170", "Fish Fingers - ₹210"
        });
        menuItems.put("Main Course", new String[]{
            "Butter Chicken - ₹280", "Dal Makhani - ₹150", "Paneer Butter Masala - ₹220",
            "Chicken Curry - ₹260", "Veg Kofta - ₹200", "Mutton Rogan Josh - ₹350"
        });
        menuItems.put("Desserts", new String[]{
            "Gulab Jamun - ₹80", "Rasmalai - ₹100", "Ice Cream - ₹120",
            "Brownie - ₹110", "Fruit Salad - ₹90", "Kheer - ₹95"
        });
        
        String[] items = menuItems.get(category);
        if (items == null || items.length == 0) {
            JOptionPane.showMessageDialog(this, "No items available in this category!", 
                                       "No Items", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Show item selection dialog
        String selectedItem = (String) JOptionPane.showInputDialog(this, 
            "Select an item to add to cart:", "Add to Cart", 
            JOptionPane.QUESTION_MESSAGE, null, items, items[0]);
        
        if (selectedItem != null) {
            // Extract price from item string (format: "Item Name - ₹Price")
            String[] parts = selectedItem.split(" - ₹");
            if (parts.length == 2) {
                String itemName = parts[0];
                double price = Double.parseDouble(parts[1]);
                
                // Get quantity
                String[] quantityOptions = {"1", "2", "3", "4", "5"};
                String quantityStr = (String) JOptionPane.showInputDialog(this, 
                    "Select quantity for " + itemName + ":", "Quantity", 
                    JOptionPane.QUESTION_MESSAGE, null, quantityOptions, quantityOptions[0]);
                
                if (quantityStr != null) {
                    int quantity = Integer.parseInt(quantityStr);
                    
                    CartItem cartItem = new CartItem(itemName, quantity, price);
                    cartItems.add(cartItem);
                    totalAmount += cartItem.getTotalPrice();
                    
                    updateCartDisplay();
                    JOptionPane.showMessageDialog(this, 
                        "🛒 " + quantity + "x " + itemName + " added to cart!\n\n" +
                        "💰 Total cart value: ₹" + String.format("%.2f", totalAmount) + "\n\n" +
                        "Continue shopping or proceed to checkout! 😊", 
                        "Added to Cart", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }
    
    private void updateCartDisplay() {
        StringBuilder cartText = new StringBuilder();
        cartText.append("CART ITEMS:\n");
        cartText.append("=".repeat(30)).append("\n");
        
        for (CartItem item : cartItems) {
            cartText.append(item.toString()).append("\n");
        }
        
        cartText.append("=".repeat(30)).append("\n");
        cartText.append("Subtotal: ₹").append(String.format("%.2f", totalAmount)).append("\n");
        
        // Calculate and display taxes
        double cgst = totalAmount * 0.0075; // 0.75% CGST
        double gst = totalAmount * 0.025; // 2.5% GST
        double totalWithTax = totalAmount + cgst + gst;
        
        cartText.append("CGST (0.75%): ₹").append(String.format("%.2f", cgst)).append("\n");
        cartText.append("GST (2.5%): ₹").append(String.format("%.2f", gst)).append("\n");
        cartText.append("=".repeat(30)).append("\n");
        cartText.append("TOTAL: ₹").append(String.format("%.2f", totalWithTax));
        
        cartArea.setText(cartText.toString());
    }
    
    private void removeFromCart() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!", 
                                       "Empty Cart", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Create a list dialog to show all cart items with their positions
        String[] options = new String[cartItems.size()];
        for (int i = 0; i < cartItems.size(); i++) {
            CartItem item = cartItems.get(i);
            options[i] = "Item " + (i + 1) + ": " + item.toString();
        }
        
        // Show list dialog for selection
        String selectedItem = (String) JOptionPane.showInputDialog(this, 
            "Select an item to modify:", "Modify Cart Item", 
            JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        
        if (selectedItem != null) {
            // Find the selected item by its position number
            for (int i = 0; i < options.length; i++) {
                if (options[i].equals(selectedItem)) {
                    CartItem selectedCartItem = cartItems.get(i);
                    
                    // Ask how many to remove
                    String removeQuantityStr = JOptionPane.showInputDialog(this, 
                        "How many " + selectedCartItem.getItemName() + " would you like to remove?\n" +
                        "Current quantity: " + selectedCartItem.getQuantity() + "\n" +
                        "Enter number to remove:", 
                        "1");
                    
                    if (removeQuantityStr != null && !removeQuantityStr.trim().isEmpty()) {
                        try {
                            int removeQuantity = Integer.parseInt(removeQuantityStr);
                            int currentQuantity = selectedCartItem.getQuantity();
                            
                            if (removeQuantity > 0 && removeQuantity <= currentQuantity) {
                                if (removeQuantity == currentQuantity) {
                                    // Remove entire item
                                    totalAmount -= selectedCartItem.getTotalPrice();
                                    cartItems.remove(i);
                                    updateCartDisplay();
                                    JOptionPane.showMessageDialog(this, 
                                        "Removed all " + currentQuantity + "x " + selectedCartItem.getItemName(), 
                                        "Item Removed", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    // Reduce quantity
                                    int newQuantity = currentQuantity - removeQuantity;
                                    double removedAmount = selectedCartItem.pricePerUnit * removeQuantity;
                                    
                                    selectedCartItem.quantity = newQuantity;
                                    selectedCartItem.totalPrice = selectedCartItem.pricePerUnit * newQuantity;
                                    totalAmount -= removedAmount;
                                    
                                    updateCartDisplay();
                                    JOptionPane.showMessageDialog(this, 
                                        "Removed " + removeQuantity + "x " + selectedCartItem.getItemName() + 
                                        "\nRemaining: " + newQuantity + "x", 
                                        "Quantity Updated", JOptionPane.INFORMATION_MESSAGE);
                                }
                            } else if (removeQuantity > currentQuantity) {
                                JOptionPane.showMessageDialog(this, 
                                    "Cannot remove more than available quantity (" + currentQuantity + ")", 
                                    "Invalid Quantity", JOptionPane.ERROR_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(this, 
                                    "Please enter a positive number!", 
                                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(this, 
                                "Please enter a valid number!", 
                                "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    return;
                }
            }
        }
    }
    
    private void clearCart() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to clear your cart?", 
            "Clear Cart", JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            cartItems.clear();
            totalAmount = 0.0;
            updateCartDisplay();
            JOptionPane.showMessageDialog(this, "Cart cleared successfully!", 
                                       "Cart Cleared", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void placeOrder() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!", "Empty Cart", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Ask for order type (Dine-in or Takeaway)
        String[] orderTypes = {"Dine-in", "Takeaway"};
        String orderType = (String) JOptionPane.showInputDialog(this, 
            "Select order type:", "Order Type", 
            JOptionPane.QUESTION_MESSAGE, null, orderTypes, orderTypes[0]);
        
        if (orderType != null) {
            String tableNumber = "";
            String orderDetails = "";
            
            if (orderType.equals("Dine-in")) {
                // Ask for table number only for dine-in
                tableNumber = JOptionPane.showInputDialog(this, "Enter table number (1-10):", "1");
                if (tableNumber == null || tableNumber.trim().isEmpty()) {
                    return; // User cancelled
                }
                orderDetails = "Table: " + tableNumber;
            } else {
                // Takeaway order
                tableNumber = "Takeaway";
                orderDetails = "Takeaway Order";
            }
            
            String[] paymentMethods = {"Cash", "Card", "UPI", "Online"};
            String paymentMethod = (String) JOptionPane.showInputDialog(this, 
                "Select payment method:", "Payment", 
                JOptionPane.QUESTION_MESSAGE, null, paymentMethods, paymentMethods[0]);
            
            if (paymentMethod != null) {
                // Calculate taxes
                double subtotal = totalAmount;
                double cgst = subtotal * 0.0075; // 0.75% CGST
                double gst = subtotal * 0.025; // 2.5% GST
                double totalWithTax = subtotal + cgst + gst;
                
                // Save order history
                if (!currentUser.isEmpty()) {
                    List<String> itemStrings = new ArrayList<>();
                    for (CartItem item : cartItems) {
                        itemStrings.add(item.toString());
                    }
                    String itemsText = String.join(", ", itemStrings);
                    OrderHistory orderHistory = new OrderHistory(itemsText, totalWithTax, tableNumber, paymentMethod);
                    userOrders.get(currentUser).add(orderHistory);
                    saveUserData(currentUser); // Save immediately
                }
                
                String thankYouMessage = "";
                if (orderType.equals("Dine-in")) {
                    thankYouMessage = "🍽️ Your food will be ready soon!\n" +
                                    "Thank you for choosing our restaurant!\n" +
                                    "Please visit again! 😊";
                } else {
                    thankYouMessage = "📦 Your takeaway order will be ready in 15-20 minutes!\n" +
                                    "Thank you for choosing our restaurant!\n" +
                                    "Please visit again! 😊";
                }
                
                JOptionPane.showMessageDialog(this, 
                    "🎉 Order placed successfully!\n\n" +
                    "📋 Order Details:\n" +
                    "• Type: " + orderType + "\n" +
                    "• " + orderDetails + "\n" +
                    "• Subtotal: ₹" + String.format("%.2f", subtotal) + "\n" +
                    "• CGST (0.75%): ₹" + String.format("%.2f", cgst) + "\n" +
                    "• GST (2.5%): ₹" + String.format("%.2f", gst) + "\n" +
                    "• Total Amount: ₹" + String.format("%.2f", totalWithTax) + "\n" +
                    "• Payment: " + paymentMethod + "\n\n" +
                    thankYouMessage, 
                    "Order Confirmed", JOptionPane.INFORMATION_MESSAGE);
                
                cartItems.clear();
                totalAmount = 0.0;
                updateCartDisplay();
                promptForReview(); // Call the new method here
            }
        }
    }
    
    private void bookTable() {
        String[] tables = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        String tableNumber = (String) JOptionPane.showInputDialog(this, 
            "Select table number:", "Book Table", 
            JOptionPane.QUESTION_MESSAGE, null, tables, tables[0]);
        
        if (tableNumber != null) {
            String date = JOptionPane.showInputDialog(this, "Enter date (YYYY-MM-DD):", "2024-12-15");
            String time = JOptionPane.showInputDialog(this, "Enter time (HH:MM):", "18:00");
            String partySize = JOptionPane.showInputDialog(this, "Enter party size:", "2");
            
            if (date != null && time != null && partySize != null) {
                // Save booking history
                if (!currentUser.isEmpty()) {
                    BookingHistory bookingHistory = new BookingHistory(tableNumber, date, time, partySize);
                    userBookings.get(currentUser).add(bookingHistory);
                    saveUserData(currentUser); // Save immediately
                }
                
                JOptionPane.showMessageDialog(this, 
                    "🎉 Table booked successfully!\n\n" +
                    "📅 Booking Details:\n" +
                    "• Table: " + tableNumber + "\n" +
                    "• Date: " + date + "\n" +
                    "• Time: " + time + "\n" +
                    "• Party Size: " + partySize + "\n\n" +
                    "🕐 We look forward to serving you!\n" +
                    "Thank you for choosing our restaurant!\n" +
                    "Please visit again! 😊", 
                    "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void searchItems() {
        String searchTerm = JOptionPane.showInputDialog(this, "Enter search term:");
        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Search results for '" + searchTerm + "':\n" +
                "• Item 1 - ₹150\n" +
                "• Item 2 - ₹200\n" +
                "• Item 3 - ₹180", 
                "Search Results", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void showHistory() {
        if (currentUser.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please login first!", 
                                       "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        StringBuilder historyText = new StringBuilder();
        historyText.append("HISTORY FOR: ").append(currentUser).append("\n");
        historyText.append("=".repeat(50)).append("\n\n");
        
        // Show order history
        List<OrderHistory> orders = userOrders.get(currentUser);
        if (orders != null && !orders.isEmpty()) {
            historyText.append("ORDER HISTORY:\n");
            historyText.append("-".repeat(30)).append("\n");
            for (OrderHistory order : orders) {
                historyText.append("Order ID: ").append(order.getOrderId()).append("\n");
                historyText.append("Items: ").append(order.getItems()).append("\n");
                historyText.append("Total: ₹").append(String.format("%.2f", order.getTotalAmount())).append("\n");
                historyText.append("Table: ").append(order.getTableNumber()).append("\n");
                historyText.append("Payment: ").append(order.getPaymentMethod()).append("\n");
                historyText.append("Date: ").append(order.getDate()).append("\n");
                historyText.append("-".repeat(30)).append("\n");
            }
        } else {
            historyText.append("No order history found.\n");
        }
        
        historyText.append("\n");
        
        // Show booking history
        List<BookingHistory> bookings = userBookings.get(currentUser);
        if (bookings != null && !bookings.isEmpty()) {
            historyText.append("BOOKING HISTORY:\n");
            historyText.append("-".repeat(30)).append("\n");
            for (BookingHistory booking : bookings) {
                historyText.append("Booking ID: ").append(booking.getBookingId()).append("\n");
                historyText.append("Table: ").append(booking.getTableNumber()).append("\n");
                historyText.append("Date: ").append(booking.getDate()).append("\n");
                historyText.append("Time: ").append(booking.getTime()).append("\n");
                historyText.append("Party Size: ").append(booking.getPartySize()).append("\n");
                historyText.append("Booked on: ").append(booking.getBookingDate()).append("\n");
                historyText.append("-".repeat(30)).append("\n");
            }
        } else {
            historyText.append("No booking history found.\n");
        }
        
        // Create a scrollable dialog
        JDialog historyDialog = new JDialog(this, "User History - " + currentUser, true);
        historyDialog.setLayout(new BorderLayout());
        
        JTextArea textArea = new JTextArea(historyText.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> historyDialog.dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        
        historyDialog.add(scrollPane, BorderLayout.CENTER);
        historyDialog.add(buttonPanel, BorderLayout.SOUTH);
        
        historyDialog.pack();
        historyDialog.setLocationRelativeTo(this);
        historyDialog.setVisible(true);
    }
    
    // Data persistence methods
    private void saveUserData(String username) {
        try {
            // Create data directory if it doesn't exist
            Files.createDirectories(Paths.get("user_data"));
            
            // Save order history
            List<OrderHistory> orders = userOrders.get(username);
            if (orders != null && !orders.isEmpty()) {
                try (PrintWriter writer = new PrintWriter(new FileWriter("user_data/" + username + "_orders.txt"))) {
                    for (OrderHistory order : orders) {
                        writer.println(order.getOrderId() + "|" + order.getItems() + "|" + 
                                     order.getTotalAmount() + "|" + order.getTableNumber() + "|" + 
                                     order.getPaymentMethod() + "|" + order.getDate());
                    }
                }
            }
            
            // Save booking history
            List<BookingHistory> bookings = userBookings.get(username);
            if (bookings != null && !bookings.isEmpty()) {
                try (PrintWriter writer = new PrintWriter(new FileWriter("user_data/" + username + "_bookings.txt"))) {
                    for (BookingHistory booking : bookings) {
                        writer.println(booking.getBookingId() + "|" + booking.getTableNumber() + "|" + 
                                     booking.getDate() + "|" + booking.getTime() + "|" + 
                                     booking.getPartySize() + "|" + booking.getBookingDate());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }
    
    private void loadUserData(String username) {
        try {
            // Load order history
            Path orderFile = Paths.get("user_data/" + username + "_orders.txt");
            if (Files.exists(orderFile)) {
                List<String> lines = Files.readAllLines(orderFile);
                List<OrderHistory> orders = new ArrayList<>();
                for (String line : lines) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 6) {
                        OrderHistory order = new OrderHistory(parts[1], Double.parseDouble(parts[2]), 
                                                           parts[3], parts[4]);
                        order.orderId = parts[0]; // Set the original order ID
                        order.date = parts[5]; // Set the original date
                        orders.add(order);
                    }
                }
                userOrders.put(username, orders);
            }
            
            // Load booking history
            Path bookingFile = Paths.get("user_data/" + username + "_bookings.txt");
            if (Files.exists(bookingFile)) {
                List<String> lines = Files.readAllLines(bookingFile);
                List<BookingHistory> bookings = new ArrayList<>();
                for (String line : lines) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 6) {
                        BookingHistory booking = new BookingHistory(parts[1], parts[2], parts[3], parts[4]);
                        booking.bookingId = parts[0]; // Set the original booking ID
                        booking.bookingDate = parts[5]; // Set the original booking date
                        bookings.add(booking);
                    }
                }
                userBookings.put(username, bookings);
            }
        } catch (IOException e) {
            System.err.println("Error loading user data: " + e.getMessage());
        }
    }
    
    private void loadAllUserData() {
        try {
            Path dataDir = Paths.get("user_data");
            if (Files.exists(dataDir)) {
                Files.list(dataDir)
                    .filter(path -> path.toString().endsWith("_orders.txt"))
                    .forEach(path -> {
                        String filename = path.getFileName().toString();
                        String username = filename.substring(0, filename.length() - 12); // Remove "_orders.txt"
                        loadUserData(username);
                    });
            }
        } catch (IOException e) {
            System.err.println("Error loading all user data: " + e.getMessage());
        }
    }
    
    // Add helper methods for user credential storage and checking
    private boolean userExists(String username) {
        Path userFile = Paths.get("user_data/users.txt");
        if (Files.exists(userFile)) {
            try {
                List<String> lines = Files.readAllLines(userFile);
                for (String line : lines) {
                    String[] parts = line.split("\\|", 2);
                    if (parts.length == 2 && parts[0].equals(username)) {
                        return true;
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading users.txt: " + e.getMessage());
            }
        }
        return false;
    }

    private String getPasswordForUser(String username) {
        Path userFile = Paths.get("user_data/users.txt");
        if (Files.exists(userFile)) {
            try {
                List<String> lines = Files.readAllLines(userFile);
                for (String line : lines) {
                    String[] parts = line.split("\\|", 2);
                    if (parts.length == 2 && parts[0].equals(username)) {
                        return parts[1];
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading users.txt: " + e.getMessage());
            }
        }
        return null;
    }

    private void saveUserCredentials(String username, String password) {
        try {
            Files.createDirectories(Paths.get("user_data"));
            Path userFile = Paths.get("user_data/users.txt");
            boolean exists = false;
            if (Files.exists(userFile)) {
                List<String> lines = Files.readAllLines(userFile);
                for (String line : lines) {
                    String[] parts = line.split("\\|", 2);
                    if (parts.length == 2 && parts[0].equals(username)) {
                        exists = true;
                        break;
                    }
                }
            }
            if (!exists) {
                try (PrintWriter writer = new PrintWriter(new FileWriter(userFile.toFile(), true))) {
                    writer.println(username + "|" + password);
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving user credentials: " + e.getMessage());
        }
    }

    private void updateUserPassword(String username, String newPassword) {
        Path userFile = Paths.get("user_data/users.txt");
        if (Files.exists(userFile)) {
            try {
                List<String> lines = Files.readAllLines(userFile);
                try (PrintWriter writer = new PrintWriter(new FileWriter(userFile.toFile()))) {
                    for (String line : lines) {
                        String[] parts = line.split("\\|", 2);
                        if (parts.length == 2 && parts[0].equals(username)) {
                            writer.println(username + "|" + newPassword);
                        } else {
                            writer.println(line);
                        }
                    }
                }
            } catch (IOException e) {
                System.err.println("Error updating user password: " + e.getMessage());
            }
        }
    }
    
    // 1. Add a method to prompt for and save a review after order placement
    private void promptForReview() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        JLabel label = new JLabel("Please rate your experience (1-5 stars):");
        String[] stars = {"1", "2", "3", "4", "5"};
        JComboBox<String> ratingBox = new JComboBox<>(stars);
        JTextArea reviewArea = new JTextArea(3, 20);
        reviewArea.setLineWrap(true);
        reviewArea.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(reviewArea);
        panel.add(label, BorderLayout.NORTH);
        panel.add(ratingBox, BorderLayout.WEST);
        panel.add(scroll, BorderLayout.CENTER);
        int result = JOptionPane.showConfirmDialog(this, panel, "Rate & Review", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String rating = (String) ratingBox.getSelectedItem();
            String review = reviewArea.getText().trim();
            saveReview(currentUser, rating, review);
            JOptionPane.showMessageDialog(this, "Thank you for your feedback!", "Review Submitted", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // 2. Add a method to load the last 5 reviews
    private java.util.List<String> loadRecentReviews(int count) {
        java.util.List<String> reviews = new ArrayList<>();
        Path reviewFile = Paths.get("user_data/reviews.txt");
        if (Files.exists(reviewFile)) {
            try {
                java.util.List<String> allLines = Files.readAllLines(reviewFile);
                int start = Math.max(0, allLines.size() - count);
                for (int i = allLines.size() - 1; i >= start; i--) {
                    String[] parts = allLines.get(i).split("\\|", 4);
                    if (parts.length >= 4) {
                        String user = parts[0];
                        String rating = parts[1];
                        String review = parts[2];
                        String date = parts[3];
                        reviews.add("[" + rating + "★] " + user + ": " + review + " (" + date + ")");
                    }
                }
            } catch (IOException e) {
                System.err.println("Error loading reviews: " + e.getMessage());
            }
        }
        return reviews;
    }

    // 3. Add a method to save reviews
    private void saveReview(String username, String rating, String review) {
        try {
            Files.createDirectories(Paths.get("user_data"));
            try (PrintWriter writer = new PrintWriter(new FileWriter("user_data/reviews.txt", true))) {
                String line = username + "|" + rating + "|" + review.replace("|", "/").replace("\n", " ") + "|" + new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
                writer.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error saving review: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RestaurantApp().setVisible(true);
        });
    }
    
    // Inner classes for cart and history tracking
    private static class CartItem {
        private String itemName;
        private int quantity;
        private double pricePerUnit;
        private double totalPrice;
        private String uniqueId;
        
        public CartItem(String itemName, int quantity, double pricePerUnit) {
            this.itemName = itemName;
            this.quantity = quantity;
            this.pricePerUnit = pricePerUnit;
            this.totalPrice = pricePerUnit * quantity;
            this.uniqueId = "ITEM_" + System.currentTimeMillis() + "_" + Math.random();
        }
        
        public String getItemName() { return itemName; }
        public int getQuantity() { return quantity; }
        public double getPricePerUnit() { return pricePerUnit; }
        public double getTotalPrice() { return totalPrice; }
        public String getUniqueId() { return uniqueId; }
        
        @Override
        public String toString() {
            return itemName + " x" + quantity + " - ₹" + String.format("%.2f", totalPrice);
        }
    }
    
    private static class OrderHistory {
        private String orderId;
        private String items;
        private double totalAmount;
        private String tableNumber;
        private String paymentMethod;
        private String date;
        
        public OrderHistory(String items, double totalAmount, String tableNumber, String paymentMethod) {
            this.orderId = "ORD" + System.currentTimeMillis();
            this.items = items;
            this.totalAmount = totalAmount;
            this.tableNumber = tableNumber;
            this.paymentMethod = paymentMethod;
            this.date = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
        }
        
        public String getOrderId() { return orderId; }
        public String getItems() { return items; }
        public double getTotalAmount() { return totalAmount; }
        public String getTableNumber() { return tableNumber; }
        public String getPaymentMethod() { return paymentMethod; }
        public String getDate() { return date; }
    }
    
    private static class BookingHistory {
        private String bookingId;
        private String tableNumber;
        private String date;
        private String time;
        private String partySize;
        private String bookingDate;
        
        public BookingHistory(String tableNumber, String date, String time, String partySize) {
            this.bookingId = "BK" + System.currentTimeMillis();
            this.tableNumber = tableNumber;
            this.date = date;
            this.time = time;
            this.partySize = partySize;
            this.bookingDate = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
        }
        
        public String getBookingId() { return bookingId; }
        public String getTableNumber() { return tableNumber; }
        public String getDate() { return date; }
        public String getTime() { return time; }
        public String getPartySize() { return partySize; }
        public String getBookingDate() { return bookingDate; }
    }
} 