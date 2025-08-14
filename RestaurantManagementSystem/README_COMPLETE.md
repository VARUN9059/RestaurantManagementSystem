# 🍽️ Restaurant Management System

A complete Java Swing-based restaurant management system with modern UI and comprehensive features.

## 🚀 Quick Start

### Option 1: One-Click Setup (Recommended)
1. Double-click `setup.bat`
2. Follow the prompts to install Java (if needed)
3. The system will automatically compile and start

### Option 2: Manual Setup
1. Install Java JDK 8 or higher
2. Run `run-simple.bat` for the standalone version
3. Or run `compile.bat` then `run-restaurant.bat` for the full system

## 📋 System Features

### 🔐 Authentication
- User login and registration
- Secure password handling
- Session management

### 🍕 Menu Management
- Browse restaurant menu
- Search for specific items
- View item details and prices
- Add items to cart

### 🛒 Order Processing
- Add/remove items from order
- Real-time total calculation
- Order confirmation
- Payment simulation

### 🏠 Table Booking
- Book tables for specific dates/times
- Select number of guests
- Booking confirmation
- Booking history

### 💳 Payment System
- Multiple payment methods
- Payment processing simulation
- Receipt generation
- Transaction history

### 📊 Order History
- View past orders
- Order status tracking
- Detailed order information

## 🏗️ System Architecture

### Simple Version (Standalone)
- **File**: `SimpleRestaurantApp.java`
- **Features**: Complete functionality without database
- **Dependencies**: Java only
- **Best for**: Quick testing and demonstration

### Full Version (Database)
- **Files**: Located in `src/main/java/com/restaurant/`
- **Features**: Complete system with database integration
- **Dependencies**: Java + MySQL/SQLite
- **Best for**: Production use

## 📁 Project Structure

```
RestaurantManagementSystem/
├── SimpleRestaurantApp.java          # Standalone application
├── setup.bat                        # One-click setup script
├── run-simple.bat                   # Run simple version
├── compile.bat                      # Compile full system
├── run-restaurant.bat               # Run full system
├── database.sql                     # Database schema
├── INSTALL_GUIDE.md                 # Installation instructions
├── README_COMPLETE.md               # This file
└── src/main/java/com/restaurant/    # Full system source
    ├── model/                       # Data models
    ├── dao/                         # Database access
    ├── service/                     # Business logic
    └── ui/                          # User interface
```

## 🔧 Installation

### Prerequisites
- Windows 10/11
- Java JDK 8 or higher
- 4GB RAM minimum
- 500MB free disk space

### Java Installation
1. Download from: https://adoptium.net/
2. Run installer and follow setup wizard
3. Add to system PATH (usually automatic)
4. Verify with: `java -version`

## 🎯 Usage Guide

### Login
- **Username**: admin
- **Password**: admin
- Or register a new account

### Main Menu
1. **Place Order**: Browse menu and place orders
2. **Table Booking**: Reserve tables for dining
3. **Logout**: End current session
4. **Exit**: Close application

### Ordering Process
1. Select items from menu
2. Add to cart
3. Review order and total
4. Proceed to checkout
5. Complete payment

### Table Booking
1. Enter your details
2. Select date and time
3. Choose number of guests
4. Confirm booking

## 🛠️ Troubleshooting

### Java Not Found
```
Error: Java is not installed or not in PATH
Solution: Install Java JDK and restart computer
```

### Compilation Errors
```
Error: Compilation failed
Solution: Check Java version and file encoding
```

### Database Connection Issues
```
Error: Cannot connect to database
Solution: Use simple version or check database settings
```

### UI Display Issues
```
Problem: Text appears garbled
Solution: Ensure UTF-8 encoding is used
```

## 🔄 Development

### Adding New Features
1. Modify the appropriate Java file
2. Recompile using `compile.bat`
3. Test thoroughly before deployment

### Database Modifications
1. Update `database.sql` schema
2. Modify DAO classes accordingly
3. Update service layer if needed

### UI Customization
1. Edit UI classes in `src/main/java/com/restaurant/ui/`
2. Modify colors, fonts, and layouts
3. Test on different screen resolutions

## 📈 Future Enhancements

### Planned Features
- [ ] Online ordering integration
- [ ] Mobile app companion
- [ ] Inventory management
- [ ] Employee management
- [ ] Customer loyalty program
- [ ] Analytics dashboard
- [ ] Multi-location support
- [ ] Payment gateway integration

### Technical Improvements
- [ ] Spring Boot migration
- [ ] REST API development
- [ ] Microservices architecture
- [ ] Cloud deployment
- [ ] Docker containerization
- [ ] CI/CD pipeline

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is open source and available under the MIT License.

## 📞 Support

For issues and questions:
1. Check the troubleshooting section
2. Review the installation guide
3. Try the simple version first
4. Check Java installation

## 🎉 Getting Started

1. **First Time Users**: Run `setup.bat`
2. **Quick Test**: Run `run-simple.bat`
3. **Full System**: Run `compile.bat` then `run-restaurant.bat`

The system is now ready to use! Enjoy managing your restaurant efficiently. 🍽️✨ 