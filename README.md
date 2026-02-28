# Smart Restaurant Management System (Kotlin JVM)

## Overview

Smart Restaurant Management System is a console-based backend simulation written in Kotlin (JVM).  
The project focuses on clean architecture, business logic separation, and core Kotlin usage rather than UI.

It demonstrates structured code design, inventory management, order processing, and secure admin authentication.

---

## Features

### Customer Mode
- View available menu items
- Add items to cart
- Stock validation before adding
- Checkout with automatic discount logic (10% discount for orders above threshold)
- View order history
- Revenue analytics

### Admin Mode
- Secure login using SHA-256 hashed password
- View total revenue
- View stored orders
- Change admin password securely

---

## Technical Highlights

- Kotlin (JVM)
- Layered architecture (model, service, data, util)
- Custom exception handling (InsufficientStockException)
- Thread-safe cart operations using @Synchronized
- File-based persistence (JSON-like structure)
- SHA-256 password hashing for admin security
- Usage of Kotlin features:
  - Data classes
  - Nullable handling
  - Collection APIs (find, sumOf, maxByOrNull)
  - Higher-order functions

---

## Project Structure
src/
│
├── model/
│   ├── FoodItem.kt
│   ├── CartItem.kt
│   ├── Order.kt
│   └── InsufficientStockException.kt
│
├── service/
│   ├── MenuService.kt
│   ├── CartService.kt
│   └── AnalyticsService.kt
│
├── data/
│   └── MenuData.kt
│
├── util/
│   └── FileManager.kt
│
└── Main.kt

## Key Design Decisions

- Business logic separated from UI layer
- Exceptions used instead of inline error printing
- Synchronized methods to prevent race conditions in shared mutable state
- Password stored as hash instead of plain text
- Modular design for maintainability and scalability

---

## How to Run

1. Compile:
   kotlinc src -include-runtime -d app.jar

2. Run:
   java -jar app.jar

---

## Purpose

This project was built to:
- Strengthen Kotlin fundamentals
- Practice clean code structuring
- Simulate backend logic without frameworks
- Demonstrate understanding of concurrency and security basics

---

## Future Improvements

- Replace file persistence with database
- Convert into REST-based backend using Spring Boot
- Build Android UI wrapper
- Add unit testing (JUnit)
- Implement coroutine-based async processing

---

## Author

sai kiran reddy k