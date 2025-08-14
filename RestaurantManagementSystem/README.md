# 🍽️ Food Ordering System

A comprehensive Java-based online food ordering system with user authentication, menu management, order processing, table booking, and payment integration.

## ✨ Features

### 🔐 User Authentication
- **Login/Registration**: Secure user authentication with username and password
- **User Profiles**: Complete user profiles with personal information
- **Password Management**: Secure password handling and updates

### 🍽️ Menu Management
- **Category-based Browsing**: Browse menu by categories (Biryani, Pizzas, Burgers, etc.)
- **Advanced Search**: Search for specific items with filters
- **Item Details**: View detailed information including prices, descriptions, dietary info
- **Dietary Preferences**: Filter by vegetarian/non-vegetarian and spicy options

### 🛒 Order Processing
- **Shopping Cart**: Add items to cart with quantities
- **Order Types**: Support for dine-in, takeaway, and delivery orders
- **Special Instructions**: Add custom instructions for each item
- **Table Selection**: Choose table number for dine-in orders
- **Order History**: View and track past orders

### 📅 Table Booking
- **Table Selection**: Choose from available tables with capacity info
- **Date & Time Booking**: Select preferred date and time
- **Party Size**: Specify number of guests
- **Booking Management**: View, modify, and cancel reservations
- **Availability Check**: Real-time table availability

### 💳 Payment Integration
- **Multiple Payment Methods**: Cash, Card, UPI, Online, Wallet
- **Payment Status Tracking**: Monitor payment status
- **Transaction Records**: Complete payment history
- **Receipt Generation**: Order confirmation and receipts

### 🔍 Search & Filter
- **Text Search**: Search by item name or description
- **Price Range Filter**: Filter by price range
- **Dietary Filters**: Vegetarian, non-vegetarian, spicy options
- **Category Filter**: Browse by specific categories

## 🛠️ System Requirements

- **Java**: 8 or higher
- **MySQL**: 5.7 or higher
- **MySQL JDBC Driver**: For database connectivity

## 📦 Installation & Setup

### 1. Prerequisites
- Install Java 8 or higher
- Install MySQL Server
- Download MySQL Connector/J

### 2. Database Setup
```bash
# Create and populate the database
mysql -u root -p < database.sql
```

### 3. Download MySQL Connector
1. Download MySQL Connector/J from: https://dev.mysql.com/downloads/connector/j/
2. Place `mysql-connector-java.jar` in the project directory

### 4. Configure Database Connection
Edit `src/main/java/com/restaurant/dao/DatabaseConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/food_ordering_system";
private static final String USERNAME = "your_username";
private static final String PASSWORD = "your_password";
```

### 5. Compile and Run
```bash
# Windows
compile.bat

# Linux/Mac
./compile.sh
```

## 🏗️ Project Structure

```
RestaurantManagementSystem/
├── database.sql                 # Database schema and sample data
├── compile.bat                  # Windows compilation script
├── compile.sh                   # Linux/Mac compilation script
├── README.md                    # This file
├── src/main/java/com/restaurant/
│   ├── FoodOrderingApp.java     # Main application entry point
│   ├── model/                   # Data models
│   │   ├── User.java
│   │   ├── Category.java
│   │   ├── MenuItem.java
│   │   ├── Order.java
│   │   ├── OrderItem.java
│   │   ├── RestaurantTable.java
│   │   ├── TableBooking.java
│   │   └── Payment.java
│   ├── dao/                     # Data Access Objects
│   │   ├── DatabaseConnection.java
│   │   ├── UserDAO.java
│   │   ├── CategoryDAO.java
│   │   ├── MenuItemDAO.java
│   │   ├── OrderDAO.java
│   │   ├── TableBookingDAO.java
│   │   └── PaymentDAO.java
│   ├── service/                 # Business logic
│   │   └── FoodOrderingService.java
│   └── ui/                      # User Interface
│       ├── LoginFrame.java
│       ├── MainMenuFrame.java
│       ├── MenuFrame.java
│       ├── SearchFrame.java
│       ├── TableBookingFrame.java
│       ├── OrderHistoryFrame.java
│       ├── BookingHistoryFrame.java
│       └── ProfileFrame.java
└── bin/                         # Compiled classes
```

## 🗄️ Database Schema

### Core Tables
- **users**: User accounts and authentication
- **categories**: Menu categories
- **menu_items**: Menu items with prices and details
- **restaurant_tables**: Available tables for booking
- **orders**: Order information
- **order_items**: Individual items in orders
- **table_bookings**: Table reservations
- **payments**: Payment records
- **search_history**: Search analytics

### Sample Data
The system comes pre-loaded with:
- 10 menu categories
- 50+ menu items
- 10 restaurant tables
- Sample user accounts

## 🚀 Usage Guide

### 1. Login/Registration
1. Start the application
2. Login with existing credentials or register a new account
3. Enter required information for registration

### 2. Main Menu
After login, access:
- **🍽️ View Menu & Order**: Browse categories and place orders
- **🔍 Search Items**: Search for specific menu items
- **📅 Book a Table**: Make table reservations
- **📋 Order History**: View past orders
- **📖 Booking History**: View table reservations
- **👤 My Profile**: Update personal information

### 3. Placing Orders
1. Select "View Menu & Order"
2. Choose a category from the dropdown
3. Click "Add to Cart" for desired items
4. Enter quantity and special instructions
5. Review cart and click "Place Order"
6. Select table number (for dine-in)
7. Choose payment method
8. Confirm order

### 4. Booking Tables
1. Select "Book a Table"
2. Choose available table number
3. Select date and time
4. Enter party size
5. Add special requests (optional)
6. Confirm booking

### 5. Searching Items
1. Select "Search Items"
2. Enter search term
3. Apply filters (price, dietary, etc.)
4. View results and add to cart

## 🎨 User Interface Features

### Modern Design
- **Responsive Layout**: Adapts to different screen sizes
- **Color Scheme**: Professional dark/light theme
- **Icons**: Intuitive emoji-based icons
- **Typography**: Clean, readable fonts

### User Experience
- **Intuitive Navigation**: Easy-to-use menu system
- **Real-time Updates**: Live status updates
- **Error Handling**: Comprehensive error messages
- **Help System**: Built-in help documentation

## 🔧 Technical Details

### Architecture
- **MVC Pattern**: Model-View-Controller separation
- **DAO Pattern**: Data Access Objects for database operations
- **Service Layer**: Business logic encapsulation
- **Swing UI**: Java Swing for user interface

### Key Features
- **Connection Pooling**: Singleton database connection
- **Prepared Statements**: SQL injection prevention
- **Transaction Management**: Order and booking integrity
- **Input Validation**: Comprehensive user input validation
- **Error Handling**: Robust error handling and recovery

## 🐛 Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Verify MySQL is running
   - Check database credentials in `DatabaseConnection.java`
   - Ensure database `food_ordering_system` exists

2. **Missing MySQL Driver**
   - Download MySQL Connector/J
   - Add to classpath: `mysql-connector-java.jar`

3. **Compilation Errors**
   - Ensure Java 8+ is installed
   - Check all dependencies are in classpath
   - Verify source file structure

4. **Runtime Errors**
   - Check database connection
   - Verify table structure matches schema
   - Review error logs

### Error Messages
- "MySQL JDBC Driver not found": Add MySQL connector to classpath
- "Connection refused": Check MySQL server status
- "Access denied": Verify database credentials
- "Table doesn't exist": Run database.sql script

## 📈 Future Enhancements

- **Web Interface**: Browser-based version
- **Mobile App**: iOS and Android applications
- **Real-time Tracking**: Live order status updates
- **Inventory Management**: Stock tracking and alerts
- **Staff Management**: Employee portal and scheduling
- **Customer Feedback**: Rating and review system
- **Advanced Analytics**: Sales reports and insights
- **Payment Gateway**: Integration with payment processors
- **Delivery Tracking**: Real-time delivery status
- **Loyalty Program**: Points and rewards system

## 📄 License

This project is for educational purposes. Feel free to modify and extend as needed.

## 🤝 Support

For issues or questions:
1. Check the troubleshooting section
2. Review error logs
3. Verify system requirements
4. Test database connection

## 📞 Contact

For technical support or feature requests, please create an issue in the project repository.

---

**🍽️ Enjoy your Food Ordering System! 🍽️** 