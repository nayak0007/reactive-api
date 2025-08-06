# Reactive Spring Boot REST API

A reactive RESTful API built with Spring Boot WebFlux, R2DBC, and Java 17.

## Features

- Fully reactive endpoints using Spring WebFlux
- Reactive database access with Spring Data R2DBC
- In-memory H2 database for development
- Server-Sent Events (SSE) for real-time data streaming
- Comprehensive exception handling
- Validation using Jakarta Bean Validation
- CORS configuration for cross-origin requests

## Technologies

- Java 17
- Spring Boot 3.x
- Spring WebFlux
- Spring Data R2DBC
- H2 Database
- Project Lombok
- Maven

## Project Structure

```
src/main/java/com/example/reactiveapi
├── ReactiveApiApplication.java
├── config
│   ├── R2dbcConfig.java
│   └── WebFluxConfig.java
├── controller
│   └── ProductController.java
├── dto
│   └── ProductDTO.java
├── exception
│   ├── ErrorResponse.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── model
│   └── Product.java
├── repository
│   └── ProductRepository.java
└── service
    ├── ProductService.java
    └── ProductServiceImpl.java

src/main/resources
├── application.properties
├── data.sql
└── schema.sql
```

## API Endpoints

| Method | URL                          | Description                                |
|--------|------------------------------|--------------------------------------------|  
| GET    | /api/products                | Get all products                           |
| GET    | /api/products/{id}           | Get product by ID                          |
| POST   | /api/products                | Create a new product                       |
| PUT    | /api/products/{id}           | Update an existing product                 |
| DELETE | /api/products/{id}           | Delete a product                           |
| GET    | /api/products/search?name=   | Search products by name                    |
| GET    | /api/products/search?maxPrice=| Find products with price <= maxPrice       |
| GET    | /api/products/stream         | Stream all products (Server-Sent Events)   |

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application using Maven:

```bash
mvn spring-boot:run
```

The application will start on port 8080 by default.

### Testing the API

You can use tools like cURL, Postman, or any HTTP client to test the API endpoints.

Example cURL commands:

```bash
# Get all products
curl http://localhost:8080/api/products

# Create a new product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"New Product","description":"Product description","price":99.99}'

# Stream products (Server-Sent Events)
curl -N http://localhost:8080/api/products/stream
```

## License

This project is licensed under the MIT License.