# Online Food Ordering System - Backend

Backend REST API for the Online Food Ordering System built using Spring Boot, Spring Security, JWT Authentication, and MySQL.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- MySQL
- Maven

---

## Features

### Authentication & Authorization
- User Registration
- User Login
- JWT-based authentication
- Role-based access control
- Secure API endpoints

### Food Management
- Create food items
- Update food items
- Delete food items
- View food items
- Category management

### Cart System
- Add items to cart
- Remove items from cart
- Update quantities
- View cart details

### Order System
- Place orders
- Track orders
- Order status management

### Payment Management
- Payment processing
- Payment status tracking

---

## Database Entities

### User
- ADMIN
- CUSTOMER

### Food Item
- AVAILABLE
- OUT OF STOCK

### Order Status
- PLACED
- PREPARING
- DELIVERED
- CANCELLED

### Payment Status
- PENDING
- COMPLETED
- FAILED

---

## Project Structure

```bash
src/main/java/
│
├── controller/
├── service/
├── dao/
├── entity/
├── dto/
├── securityConfig/
├── corsConfig/
├── exception/
├── enums/
└── util/
````

---

## Installation

### Clone the repository

```bash
git clone <repository-url>
```

### Navigate into the backend project

```bash
cd backend
```

### Configure MySQL database

Create a database:

```sql
CREATE DATABASE online_food_order;
```

---

## 🔧 Configure application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/online_food_ordering_system
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=your_secret_key
jwt.expiration=86400000
```

---

## Run the Application

### Using Maven wrapper

```bash
mvnw.cmd spring-boot:run
```

### With maven installed

```bash
mvn spring-boot:run
```

---

## Security Features

* JWT token authentication
* Password encryption
* Role-based authorization
* Protected API endpoints
* Spring Security filters

---

## API Endpoints

### Authentication

| Method | Endpoint           |
| ------ | ------------------ |
| POST   | /api/v1/auth/signup |
| POST   | /api/v1/auth/login   |

### Food Items

| Method | Endpoint        |
| ------ | --------------- |
| GET    | /api/v1/foods      |
| GET    | /api/v1/foods/{id} |
| POST   | /api/v1/foods      |
| PUT    | /api/v1/foods/{id} |
| DELETE | /api/v1/foods/{id} |

### Categories

| Method | Endpoint        |
| ------ | --------------- |
| GET    | /api/v1/categories      |
| GET    | /api/v1/categories/{id} |
| POST   | /api/v1/categories      |
| PUT    | /api/v1/categories/{id} |
| DELETE | /api/v1/categories/{id} |

### Cart

| Method | Endpoint       |
| ------ | -------------- |
| GET    | /api/v1/carts/{userId} |
| POST   | /api/v1/carts/{userId}/items |
| PUT    | /api/v1/carts/{userId}/items/{cartItemId} |
| DELETE | /api/v1/carts/{userId}/items/{cartItemId} |
| DELETE | /api/v1/carts/{userId}/items |

### Orders

| Method | Endpoint    |
| ------ | ----------- |
| GET    | /api/v1/orders |
| GET    | /api/v1/orders/users/{userId} |
| POST   | /api/v1/orders/checkout/{userId} |
| PATCH  | /api/v1/orders/{orderId}/status |

---

## Learning Outcomes

* Spring Boot development
* REST API design
* Database integration with JPA
* Authentication and authorization
* Backend architecture patterns
* Secure API development

