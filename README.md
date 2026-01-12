# Microservices Assignment Submission

Hi, this is my submission for the Microservices assignment.
I've implemented the three required services (User, Product, Order) and connected them with Docker.

## Project Overview
- **User Service**: Handles users using H2 in-memory DB.
- **Product Service**: Store products in MongoDB.
- **Order Service**: Places orders in MySQL and verifies the user exists first.


## Prerequisites

- Java 17
- Maven
- Docker & Docker Compose

## Project Structure

- `user-service`: Spring Boot app for User operations.
- `product-service`: Spring Boot app for Product operations.
- `order-service`: Spring Boot app for Order operations.
- `docker-compose.yml`: Orchestration file.

## How to Build and Run

### 1. Build the Project
Run the following command in the root directory to build all services:
```bash
mvn clean package -DskipTests
```
*Note: We skip tests for faster build during development.*

### 2. Run with Docker Compose
After building, start the system:
```bash
docker-compose up --build
```
This will start MySQL, MongoDB, and all three microservices.

## API Documentation (Swagger)

Once the services are running, you can access the Swagger UI for each service:

- **User Service**: http://localhost:8081/swagger-ui/index.html
- **Product Service**: http://localhost:8082/swagger-ui/index.html
- **Order Service**: http://localhost:8083/swagger-ui/index.html

## Testing the Application

You can use Postman or Curl.

### 1. Create a User
```bash
curl -X POST http://localhost:8081/api/users \
-H "Content-Type: application/json" \
-d '{"name": "John Doe", "email": "john@example.com"}'
```

### 2. Create a Product
```bash
curl -X POST http://localhost:8082/api/products \
-H "Content-Type: application/json" \
-d '{"name": "Laptop", "description": "High-end laptop", "price": 1200.00}'
```

### 3. Place an Order
(Replace `userId` with the ID returned from step 1)
```bash
curl -X POST http://localhost:8083/api/orders \
-H "Content-Type: application/json" \
-d '{"userId": 1, "productIds": "A1,B2", "totalAmount": 1200.00}'
```
