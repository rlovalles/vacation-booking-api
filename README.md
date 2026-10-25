# Vacation Booking API

Spring Boot REST backend for a travel booking app. Built for my WGU coursework to replace a legacy backend behind an existing Angular front end.

## What it does

- Exposes REST endpoints for vacations, excursions, customers, countries, and divisions with Spring Data REST
- Handles checkout at POST /api/checkout/purchase: creates the cart, attaches cart items, sets the order status, and returns a UUID order tracking number
- Validates the inputs the Angular front end sends
- Loads sample customers on startup without overwriting existing data

## Structure

- `entities`: JPA entities and the `StatusType` enum
- `dao`: repositories extending `JpaRepository`, with cross-origin support
- `services`: `Purchase`, `PurchaseResponse`, and the checkout service
- `controllers`: `CheckoutController`
- `config`: Spring Data REST config
- `bootstrap`: sample customer data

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

Needs the course's MySQL database (`full-stack-ecommerce`) and the WGU Angular front end. Connection settings are in `application.properties`. The API runs at `http://localhost:8080/api`.