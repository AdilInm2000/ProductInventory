# ProductInventory

A Java-based inventory management application that allows users to manage products stored in a PostgreSQL database.

## Overview

ProductInventory is a backend-oriented Java project developed to practise object-oriented programming, database integration, and clean application architecture.

The application supports product creation, retrieval, deletion, price updates, category filtering, and product searches.

## Technologies

- **Java 21** — Core application logic and object-oriented programming.
- **Maven** — Dependency management and project build.
- **PostgreSQL** — Relational database for persistent product storage.
- **JDBC** — Communication between Java and PostgreSQL.
- **JUnit 5** — Unit testing framework.
- **Mockito** — Mocking dependencies for isolated unit tests.
- **Git & GitHub** — Version control and source code hosting.

## Project Architecture

The application follows a layered architecture, separating responsibilities into different packages.

com.productinventory
│
├── Main.java
│
├── model/
│   └── Product.java
│
├── repository/
│   └── ProductRepository.java
│
├── service/
│   └── InventoryManager.java
│
├── exception/
│   └── DuplicateProductException.java
│
└── config/
    └── DatabaseConnection.java

### Package Responsibilities

- **model** — Represents the application's data through the Product class.
- **repository** — Handles database operations using JDBC.
- **service** — Contains inventory business logic.
- **exception** — Defines custom application exceptions.
- **config** — Manages database connections.
- **Main** — Initialises the application and its dependencies.

## Database Setup

### 1. Create the database

Connect to PostgreSQL and execute:

```sql
CREATE DATABASE product_inventory;
```

### 2. Create the database table

Connect to the `product_inventory` database and execute:

```sql
CREATE TABLE products (
    id BIGINT PRIMARY KEY,
    name TEXT NOT NULL,
    category TEXT NOT NULL,
    price NUMERIC(10,2) NOT NULL CHECK (price > 0)
);
```

### 3. Configure environment variables

Set the database password as an environment variable:

```bash
export DB_PASSWORD='your_password'
```

The application reads this variable using `System.getenv("DB_PASSWORD")`.

### 4. Configure database permissions

Connect to PostgreSQL using an administrator account and execute:

```sql
CREATE USER product_app WITH PASSWORD 'your_password';

GRANT CONNECT ON DATABASE product_inventory TO product_app;

\c product_inventory

GRANT USAGE ON SCHEMA public TO product_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE products TO product_app;
```

Use the same password for the `DB_PASSWORD` environment variable.

## Running the Application

### Requirements

- Java 21 or later
- Apache Maven
- PostgreSQL

### Build and run

Clone the repository and navigate to the project directory:

```bash
git clone -b feature/upload-jar-artifact https://github.com/AdilInm2000/ProductInventory.git
cd ProductInventory
```

Set the database password:

```bash
export DB_PASSWORD='your_password'
```

Compile and run:

```bash
mvn clean compile exec:java -Dexec.mainClass=com.productinventory.Main
```

## Features

- Add new products to the inventory.
- Retrieve products by ID.
- Display all products.
- Search products by name (case-insensitive).
- Filter products by category.
- Find products below a specified price.
- Update product prices.
- Delete products.
- Count products in the inventory.
- Handle duplicate product IDs with a custom exception.
- Store product prices using `BigDecimal` for accurate decimal arithmetic.

## Build and Testing

Compile the project:

```bash
mvn clean compile
```

Run the application:

```bash
mvn clean compile exec:java -Dexec.mainClass=com.productinventory.Main
```

Run the test suite:

```bash
mvn clean test
```

**Note:** JUnit 5 and Mockito dependencies are configured. Unit tests are currently being adapted to the repository-based architecture.