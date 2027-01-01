# Inventory Management System

A Java 21 console application for managing a product inventory. It supports full CRUD operations, searching, sorting, low-stock alerts, CSV persistence and unit tests, and is organized in layers using the Repository pattern.

## Tech Stack

- **Java 21**
- **Maven**
- **JUnit 5+** (unit testing)
- **CSV** file for data persistence

## Features

- Add, list, update and delete products
- Search a product by ID
- Search products by name (case-insensitive, partial match)
- Update a product's stock
- Update a product's name and price
- List low-stock products for a given threshold
- Sort products by price
- Calculate the total inventory value
- Data persisted in `products.csv`, so products are kept between runs
- Input validation with custom exceptions:
  - Price and stock cannot be negative
  - Name cannot be empty or contain commas
  - ID must be greater than 0 and unique
- Invalid console input (e.g. letters instead of numbers) is handled without crashing

## Menu

```text
===== INVENTORY MANAGEMENT SYSTEM =====
1. Add product
2. List products
3. Search product by ID
4. Update stock
5. Delete product
6. Calculate inventory value
7. Show low-stock products
8. Search products by name
9. Sort products by price
10. Update product
11. Exit
Select an option:
```

## Architecture

The project follows a layered architecture. The service depends on a `ProductRepository` interface, not on a concrete implementation, and receives it through its constructor (dependency injection).

```text
Main → InventoryService → ProductRepository ← CsvProductRepository → products.csv
```

```text
src/
├── main/java/com/diegogomez/
│   ├── app/          # Console interface (Main)
│   ├── service/      # Business rules and validations (InventoryService)
│   ├── repository/   # ProductRepository interface and CsvProductRepository
│   ├── model/        # Product entity
│   ├── exception/    # Custom exceptions
│   └── util/         # ProductFileManager (CSV reading and writing)
└── test/java/com/diegogomez/
    ├── repository/   # InMemoryProductRepository (test double)
    └── service/      # InventoryServiceTest
```

### Design decisions

- **Repository pattern:** the service does not know where the data is stored. Replacing the CSV file with a database only requires a new `ProductRepository` implementation.
- **Custom exceptions:** `InventoryService` does not print anything. It throws `InvalidProductException`, `DuplicateProductException` or `ProductNotFoundException`, all extending `InventoryException`, and `Main` decides what to show to the user.
- **Single responsibility:** validations live in the service, persistence in the repository, and console I/O in `Main`.

## Getting Started

### Requirements

- JDK 21
- Maven 3.9+

### Clone and build

```bash
git clone https://github.com/urlDiego/inventory-management-system.git
cd inventory-management-system
mvn compile
```

### Run the application

```bash
java -cp target/classes com.diegogomez.app.Main
```

The `products.csv` file is created in the directory where you run the command, the first time a product is saved.

### Run the tests

```bash
mvn test
```

## Tests

The project includes **10 unit tests** for `InventoryService`. They use an in-memory repository, so they never read or write `products.csv`.

| Area | Scenarios covered |
|---|---|
| Add product | Valid product, duplicate ID, negative price, empty name, name with comma |
| Find product | Non-existent ID |
| Update stock | Valid stock, negative stock (stock remains unchanged) |
| Delete product | Existing product is removed |
| Inventory value | Correct total for multiple products |

## Author

**urlDiego** — [GitHub](https://github.com/urlDiego)
