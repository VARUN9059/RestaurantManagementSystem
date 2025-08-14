-- Online Food Ordering System Database Schema

-- Create database
CREATE DATABASE IF NOT EXISTS food_ordering_system;
USE food_ordering_system;

-- Users table for login and registration
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15),
    full_name VARCHAR(100),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Categories table for menu organization
CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL,
    description TEXT,
    is_active BOOLEAN DEFAULT TRUE
);

-- Menu items table
CREATE TABLE menu_items (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    item_name VARCHAR(100) NOT NULL,
    category_id INT,
    price DECIMAL(10,2) NOT NULL,
    description TEXT,
    image_url VARCHAR(255),
    is_available BOOLEAN DEFAULT TRUE,
    is_vegetarian BOOLEAN DEFAULT FALSE,
    is_spicy BOOLEAN DEFAULT FALSE,
    preparation_time INT DEFAULT 15, -- in minutes
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

-- Restaurant tables for booking
CREATE TABLE restaurant_tables (
    table_id INT PRIMARY KEY AUTO_INCREMENT,
    table_number INT UNIQUE NOT NULL,
    capacity INT NOT NULL,
    table_type ENUM('2-seater', '4-seater', '6-seater', '8-seater', '10-seater') DEFAULT '4-seater',
    is_available BOOLEAN DEFAULT TRUE,
    location VARCHAR(50) DEFAULT 'Main Hall'
);

-- Orders table
CREATE TABLE orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    table_id INT NULL, -- NULL for takeaway orders
    order_type ENUM('dine-in', 'takeaway', 'delivery') DEFAULT 'dine-in',
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10,2) DEFAULT 0.00,
    tax_amount DECIMAL(10,2) DEFAULT 0.00,
    discount_amount DECIMAL(10,2) DEFAULT 0.00,
    final_amount DECIMAL(10,2) DEFAULT 0.00,
    status ENUM('pending', 'confirmed', 'preparing', 'ready', 'served', 'cancelled') DEFAULT 'pending',
    special_instructions TEXT,
    estimated_delivery_time TIMESTAMP NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (table_id) REFERENCES restaurant_tables(table_id)
);

-- Order items table
CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    item_id INT,
    quantity INT NOT NULL,
    price_per_unit DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    special_instructions TEXT,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (item_id) REFERENCES menu_items(item_id)
);

-- Table bookings
CREATE TABLE table_bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    table_id INT,
    booking_date DATE NOT NULL,
    booking_time TIME NOT NULL,
    party_size INT NOT NULL,
    duration_hours INT DEFAULT 2,
    status ENUM('pending', 'confirmed', 'cancelled', 'completed') DEFAULT 'pending',
    special_requests TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (table_id) REFERENCES restaurant_tables(table_id)
);

-- Payments table
CREATE TABLE payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    amount DECIMAL(10,2) NOT NULL,
    payment_method ENUM('cash', 'card', 'upi', 'online', 'wallet') NOT NULL,
    payment_status ENUM('pending', 'completed', 'failed', 'refunded') DEFAULT 'pending',
    transaction_id VARCHAR(100),
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

-- Search history for analytics
CREATE TABLE search_history (
    search_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    search_term VARCHAR(100) NOT NULL,
    search_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Insert sample data

-- Insert categories
INSERT INTO categories (category_name, description) VALUES
('Biryani', 'Aromatic rice dishes with rich spices and tender meat'),
('Pizzas', 'Italian pizzas with various toppings and fresh ingredients'),
('Burgers', 'Juicy burgers with fresh vegetables and premium patties'),
('Starters', 'Appetizers and snacks to start your meal'),
('Main Course', 'Delicious main dishes and curries'),
('Desserts', 'Sweet treats and ice creams'),
('Beverages', 'Refreshing drinks and soft beverages'),
('Breads', 'Fresh baked breads and naans'),
('Salads', 'Fresh and healthy salads'),
('Soups', 'Hot and comforting soups');

-- Insert menu items
INSERT INTO menu_items (item_name, category_id, price, description, is_vegetarian, is_spicy, preparation_time) VALUES
-- Biryani items
('Chicken Biryani', 1, 280.00, 'Aromatic chicken biryani with basmati rice and tender chicken pieces', FALSE, TRUE, 25),
('Mutton Biryani', 1, 320.00, 'Spicy mutton biryani with tender meat and aromatic spices', FALSE, TRUE, 30),
('Veg Biryani', 1, 220.00, 'Vegetarian biryani with mixed vegetables and aromatic spices', TRUE, FALSE, 20),
('Hyderabadi Biryani', 1, 300.00, 'Traditional Hyderabadi style biryani with special spices', FALSE, TRUE, 25),

-- Pizza items
('Margherita Pizza', 2, 350.00, 'Classic tomato and mozzarella cheese pizza', TRUE, FALSE, 20),
('Pepperoni Pizza', 2, 420.00, 'Spicy pepperoni pizza with melted cheese', FALSE, TRUE, 22),
('Veg Supreme Pizza', 2, 380.00, 'Vegetarian pizza with mixed vegetables and cheese', TRUE, FALSE, 20),
('Chicken Tikka Pizza', 2, 450.00, 'Indian style chicken tikka pizza', FALSE, TRUE, 25),
('BBQ Chicken Pizza', 2, 480.00, 'BBQ sauce topped with grilled chicken', FALSE, FALSE, 25),

-- Burger items
('Chicken Burger', 3, 180.00, 'Grilled chicken burger with fresh vegetables', FALSE, FALSE, 15),
('Veg Burger', 3, 150.00, 'Vegetarian burger with potato patty and vegetables', TRUE, FALSE, 12),
('Cheese Burger', 3, 220.00, 'Burger with extra cheese and beef patty', FALSE, FALSE, 18),
('Fish Burger', 3, 250.00, 'Fish fillet burger with tartar sauce', FALSE, FALSE, 20),

-- Starter items
('Chicken 65', 4, 200.00, 'Spicy chicken starter with curry leaves', FALSE, TRUE, 15),
('Paneer Tikka', 4, 180.00, 'Grilled paneer tikka with mint chutney', TRUE, FALSE, 12),
('French Fries', 4, 120.00, 'Crispy potato fries with seasoning', TRUE, FALSE, 8),
('Onion Rings', 4, 140.00, 'Crispy onion rings with dipping sauce', TRUE, FALSE, 10),
('Chicken Wings', 4, 250.00, 'Spicy chicken wings with hot sauce', FALSE, TRUE, 18),

-- Main Course items
('Butter Chicken', 5, 320.00, 'Creamy butter chicken curry with naan', FALSE, FALSE, 25),
('Dal Makhani', 5, 180.00, 'Creamy black lentil curry', TRUE, FALSE, 20),
('Paneer Butter Masala', 5, 260.00, 'Paneer in rich tomato gravy', TRUE, FALSE, 20),
('Chicken Curry', 5, 280.00, 'Spicy chicken curry with rice', FALSE, TRUE, 25),
('Fish Curry', 5, 300.00, 'Spicy fish curry with coconut milk', FALSE, TRUE, 25),

-- Dessert items
('Gulab Jamun', 6, 100.00, 'Sweet milk dumplings in sugar syrup', TRUE, FALSE, 5),
('Rasmalai', 6, 120.00, 'Soft cottage cheese in sweetened milk', TRUE, FALSE, 5),
('Chocolate Ice Cream', 6, 150.00, 'Rich chocolate ice cream', TRUE, FALSE, 2),
('Chocolate Brownie', 6, 180.00, 'Warm chocolate brownie with ice cream', TRUE, FALSE, 8),
('Tiramisu', 6, 220.00, 'Italian coffee-flavored dessert', TRUE, FALSE, 5),

-- Beverage items
('Coca Cola', 7, 60.00, 'Refreshing cola drink', TRUE, FALSE, 1),
('Pepsi', 7, 60.00, 'Popular carbonated drink', TRUE, FALSE, 1),
('Sprite', 7, 55.00, 'Lemon-lime flavored drink', TRUE, FALSE, 1),
('Lemonade', 7, 80.00, 'Fresh lemonade with mint', TRUE, FALSE, 3),
('Mango Shake', 7, 120.00, 'Fresh mango milkshake', TRUE, FALSE, 5),
('Coffee', 7, 100.00, 'Hot coffee with milk and sugar', TRUE, FALSE, 3),

-- Bread items
('Butter Naan', 8, 30.00, 'Soft butter naan bread', TRUE, FALSE, 5),
('Garlic Naan', 8, 40.00, 'Garlic flavored naan bread', TRUE, FALSE, 5),
('Roti', 8, 25.00, 'Whole wheat roti', TRUE, FALSE, 3),
('Tandoori Roti', 8, 35.00, 'Tandoor baked roti', TRUE, FALSE, 5),

-- Salad items
('Garden Salad', 9, 120.00, 'Fresh mixed vegetable salad', TRUE, FALSE, 5),
('Caesar Salad', 9, 180.00, 'Caesar salad with croutons and dressing', TRUE, FALSE, 8),
('Chicken Salad', 9, 220.00, 'Grilled chicken with mixed greens', FALSE, FALSE, 10),

-- Soup items
('Tomato Soup', 10, 120.00, 'Hot tomato soup with cream', TRUE, FALSE, 8),
('Chicken Soup', 10, 150.00, 'Hearty chicken soup with vegetables', FALSE, FALSE, 10),
('Mushroom Soup', 10, 130.00, 'Creamy mushroom soup', TRUE, FALSE, 8);

-- Insert restaurant tables
INSERT INTO restaurant_tables (table_number, capacity, table_type, location) VALUES
(1, 2, '2-seater', 'Window Side'),
(2, 2, '2-seater', 'Window Side'),
(3, 4, '4-seater', 'Main Hall'),
(4, 4, '4-seater', 'Main Hall'),
(5, 4, '4-seater', 'Main Hall'),
(6, 6, '6-seater', 'Garden View'),
(7, 6, '6-seater', 'Garden View'),
(8, 8, '8-seater', 'Private Area'),
(9, 8, '8-seater', 'Private Area'),
(10, 10, '10-seater', 'VIP Area');

-- Insert sample users
INSERT INTO users (username, password, email, phone, full_name, address) VALUES
('admin', 'admin123', 'admin@restaurant.com', '9876543210', 'Admin User', 'Restaurant Address'),
('john_doe', 'john123', 'john@email.com', '9876543211', 'John Doe', '123 Main Street, City'),
('sarah_smith', 'sarah123', 'sarah@email.com', '9876543212', 'Sarah Smith', '456 Oak Avenue, Town'),
('mike_wilson', 'mike123', 'mike@email.com', '9876543213', 'Mike Wilson', '789 Pine Road, Village'),
('emma_davis', 'emma123', 'emma@email.com', '9876543214', 'Emma Davis', '321 Elm Street, Borough');

-- Create indexes for better performance
CREATE INDEX idx_menu_items_category ON menu_items(category_id);
CREATE INDEX idx_menu_items_available ON menu_items(is_available);
CREATE INDEX idx_orders_user ON orders(user_id);
CREATE INDEX idx_orders_date ON orders(order_date);
CREATE INDEX idx_order_items_order ON order_items(order_id);
CREATE INDEX idx_bookings_user ON table_bookings(user_id);
CREATE INDEX idx_bookings_date ON table_bookings(booking_date);
CREATE INDEX idx_payments_order ON payments(order_id); 