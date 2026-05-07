# Food Ordering System

A complete REST API for a food ordering system built with Spring Boot.

## Technologies Used
- Java 17
- Spring Boot
- Spring Security + JWT
- PostgreSQL
- Maven

## Features
- User registration and login with JWT authentication
- Browse restaurants
- View restaurant menus
- Place and cancel orders

## API Endpoints

### Auth
- POST /auth/register - Register new user
- POST /auth/login - Login and get JWT token

### Restaurants
- GET /restaurants - Get all restaurants
- POST /restaurants - Add restaurant
- GET /restaurants/{id}/menu - View menu
- POST /restaurants/{id}/menu - Add menu item

### Orders
- POST /orders/place/{userId}/{restaurantId} - Place order
- GET /orders/my/{userId} - Get my orders
- PUT /orders/cancel/{orderId} - Cancel order

## How to Run
1. Install PostgreSQL and create database `foodorderdb`
2. Update application.properties with your DB password
3. Run `mvn spring-boot:run`
4. Use Postman to test APIs
