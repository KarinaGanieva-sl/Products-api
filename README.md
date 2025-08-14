# Products API

A scalable REST API for managing the product catalog, developed as part of a microservices architecture for Mytheresa.

---

## Features

- List all products with filtering by category
- Sorting by SKU, Price, Description, and Category (ascending or descending)
- Business discounts:
    - **Electronics:** 15%
    - **Home & Kitchen:** 25%
    - SKUs ending with `5`: special **30%** discount (highest-priority)
- Returns product details with discount information
- Integration and unit test coverage
- Ready for extension and production use

---

## Technology Stack

- Java 17+/21
- Spring Boot (Web, Data JPA)
- H2 (for development/testing)
- Lombok
- MapStruct
- JUnit 5

---

## Architecture Notes

- **Hexagonal architecture:** Domain, Application, and Adapters (Web, Database)
- **Spring Data JPA** is used for data access.
- All business rules are in service/domain layer, decoupled from the controllers.

---

## Getting Started

### Prerequisites

- Java 17+ (or Java 21+)
- Maven 3.8+

### Clone the repository


git clone <your-repo-url>
cd products-api

Build the project
mvn clean install

Run the application
By default, the application starts on port 8080 with an in-memory H2 database:

mvn spring-boot:run

Alternatively, run the jar:

java -jar target/products-api-*.jar