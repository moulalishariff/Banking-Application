# Banking Application - API Documentation

## Base URL
```
http://localhost:8080/api
```

## Response Format
All responses follow a standard format with appropriate HTTP status codes.

### Success Response
- **200 OK**: Request successful
- **201 CREATED**: Resource created successfully

### Error Response
```json
{
  "timestamp": "2024-01-30T10:15:30",
  "status": 404,
  "error": "Not Found",
  "message": "Customer not found with ID: 123"
}
```

---

## 1. Authentication APIs

### 1.1 Register User
Register a new customer account.

**Endpoint:** `POST /auth/register`

**Request Body:**
```json
{
  "fullName": "John Doe",
  "email": "john.doe@example.com",
  "password": "Password@123",
  "contactNo": "9876543210",
  "dateOfBirth": "1990-01-15",
  "addresses": [
    {
      "streetName": "123 Main Street",
      "city": "New York",
      "state": "NY",
      "pincode": 10001
    }
  ]
}
```

**Validation Rules:**
- `fullName`: Required, not blank
- `email`: Required, valid email format
- `password`: Required, min 8 chars with uppercase, lowercase, number, special character
- `contactNo`: Required, exactly 10 digits
- `dateOfBirth`: Optional, ISO date format
- `addresses`: Optional array

**Success Response (201):**
```json
{
  "customerId": 1,
  "fullName": "John Doe",
  "contactNo": "9876543210",
  "dateOfBirth": "1990-01-15",
  "login": {
    "id": 1,
    "email": "john.doe@example.com",
    "role": "CUSTOMER"
  },
  "createdAt": "2024-01-30"
}
```

---

### 1.2 Login User
Authenticate a customer.

**Endpoint:** `POST /auth/login`

**Request Body:**
```json
{
  "email": "john.doe@example.com",
  "password": "Password@123"
}
```

**Success Response (200):**
```json
"Login successful for customer: John Doe"
```

---

## 2. Customer Management APIs

### 2.1 Get All Customers
Retrieve all registered customers.

**Endpoint:** `GET /customers`

**Success Response (200):**
```json
[
  {
    "customerId": 1,
    "fullName": "John Doe",
    "contactNo": "9876543210",
    "dateOfBirth": "1990-01-15",
    "createdAt": "2024-01-30"
  }
]
```

---

### 2.2 Get Customer by ID
Retrieve a specific customer by ID.

**Endpoint:** `GET /customers/{cust_id}`

**Path Parameters:**
- `cust_id` (Long): Customer ID

**Success Response (200):**
```json
{
  "customerId": 1,
  "fullName": "John Doe",
  "contactNo": "9876543210",
  "dateOfBirth": "1990-01-15",
  "addresses": [
    {
      "addressId": 1,
      "streetName": "123 Main Street",
      "city": "New York",
      "state": "NY",
      "pincode": 10001
    }
  ]
}
```

---

### 2.3 Create Customer
Create a new customer.

**Endpoint:** `POST /customers`

**Request Body:**
```json
{
  "fullName": "Jane Smith",
  "contactNo": "9876543211",
  "dateOfBirth": "1992-05-20"
}
```

**Success Response (201):**
```json
{
  "customerId": 2,
  "fullName": "Jane Smith",
  "contactNo": "9876543211",
  "dateOfBirth": "1992-05-20"
}
```

---

### 2.4 Update Customer
Update customer details.

**Endpoint:** `PUT /customers?custId={custId}`

**Query Parameters:**
- `custId` (Long): Customer ID

**Request Body:**
```json
{
  "fullName": "Jane Smith Updated",
  "contactNo": "9999999999",
  "dateOfBirth": "1992-05-20"
}
```

**Success Response (200):**
```json
{
  "customerId": 2,
  "fullName": "Jane Smith Updated",
  "contactNo": "9999999999"
}
```

---

### 2.5 Delete Customer
Delete a customer by ID.

**Endpoint:** `DELETE /customers/{cust_id}`

**Path Parameters:**
- `cust_id` (Long): Customer ID

**Success Response (200):**
```json
"Customer deleted successfully"
```

---

### 2.6 Update Customer Contact
Update only the contact number.

**Endpoint:** `PATCH /customers/{cust_id}?contactNo={contactNo}`

**Path Parameters:**
- `cust_id` (Long): Customer ID

**Query Parameters:**
- `contactNo` (String): New contact number

**Success Response (200):**
```json
{
  "customerId": 1,
  "fullName": "John Doe",
  "contactNo": "9999999999"
}
```

---

### 2.7 Search Customers by Name
Find customers by name (partial match).

**Endpoint:** `GET /customers/search/name?name={name}`

**Query Parameters:**
- `name` (String): Search term

**Success Response (200):**
```json
[
  {
    "customerId": 1,
    "fullName": "John Doe",
    "contactNo": "9876543210"
  }
]
```

---

### 2.8 Search Customers by Date of Birth
Find customers by date of birth.

**Endpoint:** `GET /customers/search/dob?dob={dob}`

**Query Parameters:**
- `dob` (Date): Date in ISO format (YYYY-MM-DD)

**Success Response (200):**
```json
[
  {
    "customerId": 1,
    "fullName": "John Doe",
    "dateOfBirth": "1990-01-15"
  }
]
```

---

### 2.9 Get Customer by Email
Find a customer by email address.

**Endpoint:** `GET /customers/search/email?email={email}`

**Query Parameters:**
- `email` (String): Email address

**Success Response (200):**
```json
{
  "customerId": 1,
  "fullName": "John Doe",
  "login": {
    "email": "john.doe@example.com"
  }
}
```

---

## 3. Account Management APIs

### 3.1 Create Account
Create a new bank account.

**Endpoint:** `POST /accounts`

**Request Body:**
```json
{
  "accountType": "SAVING",
  "initialDeposit": 5000.0,
  "customerId": 1
}
```

**Validation Rules:**
- `accountType`: Required, must be "SAVING" or "CURRENT"
- `initialDeposit`: Required, must be positive
- `customerId`: Required, must exist

**Success Response (201):**
```json
{
  "accountNo": 1,
  "accountType": "SAVING",
  "balance": 5000.0,
  "createdAt": "2024-01-30",
  "isFrozen": false
}
```

---

### 3.2 Get Account by ID
Retrieve account details.

**Endpoint:** `GET /accounts/{account_id}`

**Path Parameters:**
- `account_id` (Long): Account number

**Success Response (200):**
```json
{
  "accountNo": 1,
  "accountType": "SAVING",
  "balance": 5000.0,
  "isFrozen": false,
  "customer": {
    "customerId": 1,
    "fullName": "John Doe"
  }
}
```

---

### 3.3 Get All Accounts
Retrieve all accounts.

**Endpoint:** `GET /accounts`

**Success Response (200):**
```json
[
  {
    "accountNo": 1,
    "accountType": "SAVING",
    "balance": 5000.0
  }
]
```

---

### 3.4 Get Accounts by Customer ID
Retrieve all accounts for a specific customer.

**Endpoint:** `GET /accounts/customer/{custId}`

**Path Parameters:**
- `custId` (Long): Customer ID

**Success Response (200):**
```json
[
  {
    "accountNo": 1,
    "accountType": "SAVING",
    "balance": 5000.0
  },
  {
    "accountNo": 2,
    "accountType": "CURRENT",
    "balance": 10000.0
  }
]
```

---

### 3.5 Update Account
Update account details.

**Endpoint:** `PUT /accounts`

**Request Body:**
```json
{
  "accountNo": 1,
  "accountType": "CURRENT",
  "balance": 7000.0
}
```

**Success Response (200):**
```json
{
  "accountNo": 1,
  "accountType": "CURRENT",
  "balance": 7000.0
}
```

---

### 3.6 Delete Account
Delete an account (balance must be zero).

**Endpoint:** `DELETE /accounts/{account_id}`

**Path Parameters:**
- `account_id` (Long): Account number

**Success Response (200):**
```json
"Account deleted successfully"
```

**Error Response (400):**
```json
{
  "status": 400,
  "error": "Invalid Transaction",
  "message": "Cannot delete account with positive balance. Current balance: 5000.0"
}
```

---

### 3.7 Get Account Balance
Get current account balance.

**Endpoint:** `GET /accounts/{account_id}/balance`

**Path Parameters:**
- `account_id` (Long): Account number

**Success Response (200):**
```json
5000.0
```

---

### 3.8 Check if Account Exists
Verify if an account exists.

**Endpoint:** `GET /accounts/exists/{account_id}`

**Path Parameters:**
- `account_id` (Long): Account number

**Success Response (200):**
```json
true
```

---

### 3.9 Freeze Account
Freeze an account to prevent transactions.

**Endpoint:** `POST /accounts/{account_id}/freeze`

**Path Parameters:**
- `account_id` (Long): Account number

**Success Response (200):**
```json
"Account frozen successfully"
```

---

### 3.10 Unfreeze Account
Unfreeze a frozen account.

**Endpoint:** `POST /accounts/{account_id}/unfreeze`

**Path Parameters:**
- `account_id` (Long): Account number

**Success Response (200):**
```json
"Account unfrozen successfully"
```

---

### 3.11 Get Account Holder Details
Get customer details for an account.

**Endpoint:** `GET /accounts/{account_id}/holder`

**Path Parameters:**
- `account_id` (Long): Account number

**Success Response (200):**
```json
{
  "customerId": 1,
  "fullName": "John Doe",
  "contactNo": "9876543210"
}
```

---

## 4. Transaction Management APIs

### 4.1 Deposit Money
Deposit money into an account.

**Endpoint:** `POST /accounts/{account_id}/deposit?amount={amount}`

**Path Parameters:**
- `account_id` (Long): Account number

**Query Parameters:**
- `amount` (Double): Amount to deposit (must be positive)

**Success Response (200):**
```json
"Deposit successful. New balance: 6000.0"
```

**Error Responses:**
- **400**: "Deposit amount must be positive"
- **400**: "Cannot deposit to frozen account"
- **404**: "Account not found with account number: {id}"

---

### 4.2 Withdraw Money
Withdraw money from an account.

**Endpoint:** `POST /accounts/{account_id}/withdraw?amount={amount}`

**Path Parameters:**
- `account_id` (Long): Account number

**Query Parameters:**
- `amount` (Double): Amount to withdraw (must be positive)

**Success Response (200):**
```json
"Withdrawal successful. New balance: 4000.0"
```

**Error Responses:**
- **400**: "Insufficient balance in account 1. Available: 5000.00, Required: 6000.00"
- **400**: "Cannot withdraw from frozen account"

---

### 4.3 Transfer Money
Transfer money between accounts.

**Endpoint:** `POST /accounts/{from}/transfer/{to}?amount={amount}`

**Path Parameters:**
- `from` (Long): Source account number
- `to` (Long): Target account number

**Query Parameters:**
- `amount` (Double): Amount to transfer

**Success Response (200):**
```json
"Transfer successful. Amount: 1000.00 transferred from account 1 to account 2"
```

**Alternative Endpoint:** `POST /accounts/transfer`

**Request Body:**
```json
{
  "sourceAccountId": 1,
  "targetAccountId": 2,
  "amount": 1000.0,
  "description": "Payment for services"
}
```

**Error Responses:**
- **400**: "Cannot transfer to the same account"
- **400**: "Source account is frozen"
- **400**: "Target account is frozen"
- **400**: Insufficient balance error

---

### 4.4 Get Account Transactions
Get all transactions for an account.

**Endpoint:** `GET /accounts/{account_id}/transactions`

**Path Parameters:**
- `account_id` (Long): Account number

**Success Response (200):**
```json
[
  {
    "transactionId": 1,
    "amount": 1000.0,
    "transactionType": "DEPOSIT",
    "timeStamp": "2024-01-30T10:15:30",
    "status": "SUCCESS",
    "description": "Deposit to account 1"
  }
]
```

---

### 4.5 Get Transactions Between Dates
Get transactions within a date range.

**Endpoint:** `GET /accounts/{accountId}/transactions/dates?startDate={startDate}&endDate={endDate}`

**Path Parameters:**
- `accountId` (Long): Account number

**Query Parameters:**
- `startDate` (Date): Start date (YYYY-MM-DD)
- `endDate` (Date): End date (YYYY-MM-DD)

**Success Response (200):**
```json
[
  {
    "transactionId": 1,
    "amount": 1000.0,
    "transactionType": "TRANSFER",
    "timeStamp": "2024-01-25T14:30:00",
    "status": "SUCCESS"
  }
]
```

---

## Error Codes

| Status Code | Description |
|-------------|-------------|
| 200 | Success |
| 201 | Created |
| 400 | Bad Request (Validation Error, Business Logic Error) |
| 404 | Not Found (Customer/Account Not Found) |
| 409 | Conflict (Customer Already Exists) |
| 500 | Internal Server Error |

---

## Testing with cURL

### Register a User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "Test User",
    "email": "test@example.com",
    "password": "Test@1234",
    "contactNo": "9876543210"
  }'
```

### Create an Account
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountType": "SAVING",
    "initialDeposit": 10000,
    "customerId": 1
  }'
```

### Deposit Money
```bash
curl -X POST "http://localhost:8080/api/accounts/1/deposit?amount=5000"
```

### Transfer Money
```bash
curl -X POST "http://localhost:8080/api/accounts/1/transfer/2?amount=1000"
```

---

**End of API Documentation**
