# Vacation Booking API

Spring Boot REST backend for a travel booking app. Built for my WGU coursework to replace a legacy backend behind an existing Angular front end.

## What it does

- Exposes REST endpoints for vacations, excursions, customers, countries, and divisions with Spring Data REST
- Handles checkout at POST /api/checkout/purchase: creates the cart, attaches cart items, sets the order status, and returns a UUID order tracking number
- Validates the inputs the Angular front end sends
- Loads sample customers on startup without overwriting existing data

## Structure

- entities: JPA entities and the StatusType enum
- dao: repositories extending JpaRepository, with cross-origin support
- services: Purchase, PurchaseResponse, and the checkout service
- controllers: CheckoutController
- config: Spring Data REST config
- bootstrap: sample customer data

## Screenshots

**Checkout from the Angular front end, no network errors**

![Checkout purchase](screenshots/checkout-purchase.jpg)

**Order data saved in MySQL**

![Carts table](screenshots/Carts.jpg)
![Cart items table](screenshots/CartItems.jpg)
![Excursion and cart item join table](screenshots/Excursion-cartItem.jpg)
![Customers table](screenshots/Customer-MySQL.jpg)
![Excursions table](screenshots/Excursions.jpg)

## Tech stack

Java 17, Spring Boot 3.3, Spring Data JPA, Spring Data REST, Lombok, MySQL, Maven

## Running it

Built in WGU's lab environment and tested locally. Everything needed to run it is in this repo: the Spring backend, the Angular front end, and the database script.

### Requirements

- Java 17
- MySQL Server and MySQL Workbench
- Node.js

### Steps

### Steps

1. In MySQL Workbench, run database/create_and_populate_db.sql. It creates the full-stack-ecommerce database and the ecommerceapp user.
2. Start this app in IntelliJ. The API runs at http://localhost:8080/api.
3. In the frontend folder, run npm install, then npx ng serve, and open http://localhost:4200.

Keep the Spring app and the Angular app running at the same time. Connection settings are in application.properties.