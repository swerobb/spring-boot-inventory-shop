# Spring Boot Inventory Shop

A simple inventory and storefront web application built with Spring Boot using the MVC architecture. The app manages products and parts, enforces inventory constraints, and allows users to simulate purchases through a “Buy Now” feature.

## Features

- MVC architecture (Model–View–Controller)
- Product and part management (CRUD operations)
- Inventory validation with minimum and maximum limits
- “Buy Now” functionality that decrements product inventory
- Success and error messages for purchase attempts
- H2 embedded database
- Server-rendered HTML using Thymeleaf

## Tech Stack

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA (Hibernate)
- Thymeleaf
- H2 Database
- Maven

## Running the Application

### Prerequisites
- Java 17 recommended
- Maven

### Run in IntelliJ
1. Open the project in IntelliJ.
2. Locate the main class with `@SpringBootApplication`.
3. Right-click the class and select:
