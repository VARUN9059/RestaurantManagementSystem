package com.restaurant.ui;

import com.restaurant.model.*;
import com.restaurant.service.RestaurantService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Vector;

public class MenuFrame extends JFrame {
    private User currentUser;
    private RestaurantService restaurantService;
    private JComboBox<Category> categoryComboBox;
    private JTable itemsTable;
    private DefaultTableModel tableModel;
    private JTextArea cartArea;
    private List<OrderItem> cartItems;
    private double totalAmount;
    
    public MenuFrame(User user, RestaurantService service) {
        this.currentUser = user;
        this.restaurantService = service;
        this.cartItems = new Vector<>();
        this.totalAmount = 0.0;
        initializeComponents();
        loadCategories();
    }
    
    private void initializeComponents() {
        setTitle("Restaurant Menu - " + currentUser.getUsername());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Top panel for category selection
        JPanel topPanel = new JPanel(new FlowLayout());
        JLabel categoryLabel = new JLabel("Select Category:");
        categoryComboBox = new JComboBox<>();
        categoryComboBox.addActionListener(e -> loadItemsByCategory());
        topPanel.add(categoryLabel);
        topPanel.add(categoryComboBox);
        
        // Center panel with items table and cart
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        
        // Items table panel
        JPanel itemsPanel = new JPanel(new BorderLayout());
        itemsPanel.setBorder(BorderFactory.createTitledBorder("Menu Items"));
        
        // Create table
        String[] columnNames = {"Item Name", "Price", "Description", "Action"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; // Only action column is editable
            }
        };
        itemsTable = new JTable(tableModel);
        itemsTable.setRowHeight(30);
        JScrollPane tableScrollPane = new JScrollPane(itemsTable);
        itemsPanel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Cart panel
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setBorder(BorderFactory.createTitledBorder("Your Cart"));
        
        cartArea = new JTextArea();
        cartArea.setEditable(false);
        cartArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane cartScrollPane = new JScrollPane(cartArea);
        cartPanel.add(cartScrollPane, BorderLayout.CENTER);
        
        // Cart buttons
        JPanel cartButtonsPanel = new JPanel(new FlowLayout());
        JButton clearCartButton = new JButton("Clear Cart");
        JButton placeOrderButton = new JButton("Place Order");
        JButton backButton = new JButton("Back to Main Menu");
        
        clearCartButton.addActionListener(e -> clearCart());
        placeOrderButton.addActionListener(e -> placeOrder());
        backButton.addActionListener(e -> goBack());
        
        cartButtonsPanel.add(clearCartButton);
        cartButtonsPanel.add(placeOrderButton);
        cartButtonsPanel.add(backButton);
        cartPanel.add(cartButtonsPanel, BorderLayout.SOUTH);
        
        // Add panels to split pane
        splitPane.setLeftComponent(itemsPanel);
        splitPane.setRightComponent(cartPanel);
        splitPane.setDividerLocation(500);
        
        // Add all panels to main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
    }
    
    private void loadCategories() {
        List<Category> categories = restaurantService.getAllCategories();
        categoryComboBox.removeAllItems();
        categoryComboBox.addItem(new Category(0, "All Categories", ""));
        
        for (Category category : categories) {
            categoryComboBox.addItem(category);
        }
    }
    
    private void loadItemsByCategory() {
        tableModel.setRowCount(0);
        Category selectedCategory = (Category) categoryComboBox.getSelectedItem();
        
        List<Item> items;
        if (selectedCategory.getCategoryId() == 0) {
            items = restaurantService.getAllItems();
        } else {
            items = restaurantService.getItemsByCategory(selectedCategory.getCategoryId());
        }
        
        for (Item item : items) {
            JButton addButton = new JButton("Add to Cart");
            addButton.addActionListener(e -> addToCart(item));
            
            Object[] row = {
                item.getItemName(),
                "₹" + String.format("%.2f", item.getPrice()),
                item.getDescription(),
                addButton
            };
            tableModel.addRow(row);
        }
    }
    
    private void addToCart(Item item) {
        String quantityStr = JOptionPane.showInputDialog(this, 
            "Enter quantity for " + item.getItemName() + ":", "1");
        
        if (quantityStr != null && !quantityStr.trim().isEmpty()) {
            try {
                int quantity = Integer.parseInt(quantityStr);
                if (quantity > 0) {
                    OrderItem orderItem = new OrderItem(item.getItemId(), quantity, item.getPrice());
                    orderItem.setItemName(item.getItemName());
                    cartItems.add(orderItem);
                    totalAmount += orderItem.getTotalPrice();
                    updateCartDisplay();
                    
                    JOptionPane.showMessageDialog(this, 
                        quantity + "x " + item.getItemName() + " added to cart!", 
                        "Added to Cart", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Quantity must be greater than 0.", 
                        "Invalid Quantity", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number.", 
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void updateCartDisplay() {
        StringBuilder cartText = new StringBuilder();
        cartText.append("CART ITEMS:\n");
        cartText.append("=".repeat(30)).append("\n");
        
        for (OrderItem item : cartItems) {
            cartText.append(String.format("%s x%d - ₹%.2f\n", 
                item.getItemName(), item.getQuantity(), item.getTotalPrice()));
        }
        
        cartText.append("=".repeat(30)).append("\n");
        cartText.append(String.format("TOTAL: ₹%.2f", totalAmount));
        
        cartArea.setText(cartText.toString());
    }
    
    private void clearCart() {
        cartItems.clear();
        totalAmount = 0.0;
        updateCartDisplay();
    }
    
    private void placeOrder() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!", 
                "Empty Cart", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Get table number
        String tableStr = JOptionPane.showInputDialog(this, 
            "Enter table number (1-10):", "1");
        
        if (tableStr != null && !tableStr.trim().isEmpty()) {
            try {
                int tableNumber = Integer.parseInt(tableStr);
                if (tableNumber >= 1 && tableNumber <= 10) {
                    // Create order
                    Order order = new Order(currentUser.getUserId(), tableNumber);
                    order.setOrderItems(cartItems);
                    order.setTotalAmount(totalAmount);
                    
                    int orderId = restaurantService.createOrder(order);
                    if (orderId > 0) {
                        JOptionPane.showMessageDialog(this, 
                            "Order placed successfully! Order ID: " + orderId + 
                            "\nTotal Amount: ₹" + String.format("%.2f", totalAmount), 
                            "Order Placed", JOptionPane.INFORMATION_MESSAGE);
                        
                        // Process payment
                        processPayment(orderId, totalAmount);
                        
                        // Clear cart
                        clearCart();
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to place order.", 
                            "Order Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Table number must be between 1 and 10.", 
                        "Invalid Table", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid table number.", 
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void processPayment(int orderId, double amount) {
        String[] paymentMethods = {"Cash", "Card", "UPI", "Online"};
        String selectedMethod = (String) JOptionPane.showInputDialog(this,
            "Select payment method:", "Payment",
            JOptionPane.QUESTION_MESSAGE, null,
            paymentMethods, paymentMethods[0]);
        
        if (selectedMethod != null) {
            boolean paymentSuccess = restaurantService.processPayment(orderId, amount, selectedMethod.toLowerCase());
            if (paymentSuccess) {
                JOptionPane.showMessageDialog(this, 
                    "Payment processed successfully!\nMethod: " + selectedMethod, 
                    "Payment Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Payment failed.", 
                    "Payment Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void goBack() {
        this.dispose();
        new MainMenuFrame(currentUser, restaurantService).setVisible(true);
    }
} 