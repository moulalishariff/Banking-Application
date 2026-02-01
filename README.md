# Banking Application - RESTful API

A comprehensive Banking Application built with Spring Boot and MySQL that simulates basic banking operations including user management, account management, and transaction handling.

## 📋 Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Installation](#installation)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Testing](#testing)
- [Project Structure](#project-structure)

## ✨ Features

### 1. User Registration & Login
- Customer registration with validation
- Login authentication
- Email and password validation

### 2. Customer Management
- Create, read, update, and delete customers
- Search customers by name, email, or date of birth
- Update customer details (name, contact, address, DOB)
- Manage customer addresses

### 3. Account Management
- Create bank accounts (Saving/Current)
- View account details and balance
- Update account information
- Delete accounts (with balance checks)
- Freeze/Unfreeze accounts
- Get all accounts by customer

### 4. Transaction Management
- Deposit money
- Withdraw money
- Transfer money between accounts
- View transaction history
- Get transactions between specific dates
- Transaction validation and error handling

## 🛠 Technologies Used

- **Java 17**
- **Spring Boot 3.2.1**
  - Spring Web
  - Spring Data JPA
  - Spring Validation
- **MySQL 8.0+**
- **Lombok** - For reducing boilerplate code
- **Maven** - Dependency management
- **JUnit 5** - Unit testing
- **Mockito** - Mocking framework

## 📦 Prerequisites

Before running this application, ensure you have:

1. **Java Development Kit (JDK) 17 or higher**
   ```bash
   java -version
   ```

2. **Maven 3.6+**
   ```bash
   mvn -version
   ```

3. **MySQL 8.0+**
   ```bash
   mysql --version
   ```

4. **Git** (optional, for cloning)

## 💾 Database Setup

1. **Start MySQL Server**

2. **Create Database**
   ```sql
   CREATE DATABASE banking_db;
   USE banking_db;
   ```

3. **Update Database Configuration**
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```

4. **Note**: The application uses Hibernate's `ddl-auto=update`, so tables will be created automatically on first run.

## 🚀 Installation

1. **Navigate to project directory**
   ```bash
   cd banking-application
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

## ▶️ Running the Application

### Method 1: Using Maven
```bash
mvn spring-boot:run
```

### Method 2: Using Java
```bash
mvn clean package
java -jar target/banking-application-1.0.0.jar
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### Base URL
```
http://localhost:8080/api
```

### 1. Authentication Endpoints

#### Register User
```http
POST /api/auth/register
Content-Type: application/json

{
  "fullName": "John Doe",
  "email": "john.doe@example.com",
  "password": "Password@123",
  "contactNo": "9876543210",
  "dateOfBirth": "1990-01-15",
  "addresses": [
    {
      "streetName": "123 Main St",
      "city": "New York",
      "state": "NY",
      "pincode": 10001
    }
  ]
}
```

#### Login User
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "john.doe@example.com",
  "password": "Password@123"
}
```

### 2. Customer Endpoints

#### Get All Customers
```http
GET /api/customers
```

#### Get Customer by ID
```http
GET /api/customers/{cust_id}
```

#### Create Customer
```http
POST /api/customers
Content-Type: application/json

{
  "fullName": "Jane Smith",
  "contactNo": "9876543211",
  "dateOfBirth": "1992-05-20"
}
```

#### Update Customer
```http
PUT /api/customers?custId=1
Content-Type: application/json

{
  "fullName": "Jane Smith Updated",
  "contactNo": "9876543211"
}
```

#### Delete Customer
```http
DELETE /api/customers/{cust_id}
```

### 3. Account Endpoints

#### Create Account
```http
POST /api/accounts
Content-Type: application/json

{
  "accountType": "SAVING",
  "initialDeposit": 5000.0,
  "customerId": 1
}
```

#### Get Account Balance
```http
GET /api/accounts/{account_id}/balance
```

#### Freeze Account
```http
POST /api/accounts/{account_id}/freeze
```

### 4. Transaction Endpoints

#### Deposit Money
```http
POST /api/accounts/{account_id}/deposit?amount=1000.0
```

#### Withdraw Money
```http
POST /api/accounts/{account_id}/withdraw?amount=500.0
```

#### Transfer Money
```http
POST /api/accounts/{from}/transfer/{to}?amount=1000.0
```

## 🧪 Testing

### Run Unit Tests
```bash
mvn test
```

### Test Coverage
The project includes comprehensive unit tests for:
- Transaction Service (Deposit, Withdraw, Transfer)
- Account Service (CRUD operations, Freeze/Unfreeze)

## 📁 Project Structure

```
banking-application/
├── src/
│   ├── main/
│   │   ├── java/com/banking/
│   │   │   ├── controller/          # REST Controllers
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── entity/              # JPA Entities
│   │   │   ├── exception/           # Custom Exceptions
│   │   │   ├── repository/          # JPA Repositories
│   │   │   ├── service/             # Service Interfaces
│   │   │   ├── service/impl/        # Service Implementations
│   │   │   └── BankingApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/banking/
│           └── service/impl/        # Unit Tests
├── pom.xml
└── README.md
```

## 🔑 Key Features Implemented

### Input Field Validations
- Email validation (proper format)
- Password validation (minimum 8 characters with complexity rules)
- Contact number validation (10 digits)
- Not null/blank validations on required fields
- Amount validations (positive values)

### Custom Queries (Native & JPQL)
- Find customer by email
- Find customers by name (case-insensitive partial match)
- Find accounts by customer ID
- Find transactions by account and date range

### Exception Handling
- Custom exceptions for business logic
- Global exception handler with standardized error responses
- HTTP status codes (404, 400, 409, 500)

## 🔒 Security Note

This is a basic implementation for learning purposes. For production:
- Implement password encryption (BCrypt)
- Add JWT authentication
- Enable HTTPS
- Add authorization and role-based access control

## 👥 Contributors

Banking App Development Team

---

**Happy Banking! 🏦💰**
