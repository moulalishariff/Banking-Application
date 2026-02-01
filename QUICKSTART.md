# Banking Application - Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Step 1: Verify Prerequisites

```bash
# Check Java version (need 17+)
java -version

# Check Maven version (need 3.6+)
mvn -version

# Check MySQL is running
mysql --version
```

### Step 2: Setup Database

```bash
# Login to MySQL
mysql -u root -p

# Create database
CREATE DATABASE banking_db;
exit;
```

### Step 3: Configure Application

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Step 4: Build and Run

```bash
# Build the application
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start at: `http://localhost:8080`

### Step 5: Test the APIs

#### 5.1 Register a Customer
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "John Doe",
    "email": "john@example.com",
    "password": "Password@123",
    "contactNo": "9876543210"
  }'
```

Expected Response:
```json
{
  "customerId": 1,
  "fullName": "John Doe",
  "email": "john@example.com",
  ...
}
```

#### 5.2 Create a Bank Account
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountType": "SAVING",
    "initialDeposit": 10000.0,
    "customerId": 1
  }'
```

Expected Response:
```json
{
  "accountNo": 1,
  "accountType": "SAVING",
  "balance": 10000.0,
  ...
}
```

#### 5.3 Deposit Money
```bash
curl -X POST "http://localhost:8080/api/accounts/1/deposit?amount=5000"
```

Expected Response:
```
"Deposit successful. New balance: 15000.0"
```

#### 5.4 Check Balance
```bash
curl http://localhost:8080/api/accounts/1/balance
```

Expected Response:
```
15000.0
```

#### 5.5 Withdraw Money
```bash
curl -X POST "http://localhost:8080/api/accounts/1/withdraw?amount=2000"
```

Expected Response:
```
"Withdrawal successful. New balance: 13000.0"
```

---

## 📊 Complete Workflow Example

### Scenario: Two customers transfer money

```bash
# 1. Register first customer
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "Alice Smith",
    "email": "alice@example.com",
    "password": "Alice@123",
    "contactNo": "9876543210"
  }'

# 2. Register second customer
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "Bob Johnson",
    "email": "bob@example.com",
    "password": "Bob@12345",
    "contactNo": "9876543211"
  }'

# 3. Create account for Alice (customerId: 1)
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountType": "SAVING",
    "initialDeposit": 50000.0,
    "customerId": 1
  }'

# 4. Create account for Bob (customerId: 2)
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountType": "CURRENT",
    "initialDeposit": 25000.0,
    "customerId": 2
  }'

# 5. Alice transfers money to Bob
curl -X POST "http://localhost:8080/api/accounts/1/transfer/2?amount=10000"

# 6. Check Alice's new balance
curl http://localhost:8080/api/accounts/1/balance
# Expected: 40000.0

# 7. Check Bob's new balance
curl http://localhost:8080/api/accounts/2/balance
# Expected: 35000.0

# 8. Get transaction history for Alice's account
curl http://localhost:8080/api/accounts/1/transactions
```

---

## 🔍 Verification Queries

Check data directly in MySQL:

```sql
-- Connect to database
mysql -u root -p banking_db

-- View all customers
SELECT * FROM customers;

-- View all accounts with customer names
SELECT a.account_no, a.account_type, a.balance, c.full_name
FROM accounts a
JOIN customers c ON a.customer_id = c.customer_id;

-- View all transactions
SELECT t.transaction_id, t.transaction_type, t.amount, t.status, t.time_stamp
FROM transactions t
ORDER BY t.time_stamp DESC;

-- Get account balance summary
SELECT c.full_name, a.account_type, a.balance
FROM accounts a
JOIN customers c ON a.customer_id = c.customer_id;
```

---

## ⚠️ Common Issues

### Issue 1: Port 8080 Already in Use
**Solution**: Change port in `application.properties`
```properties
server.port=8081
```

### Issue 2: Database Connection Refused
**Solution**: 
- Ensure MySQL is running: `sudo service mysql start`
- Check credentials in application.properties

### Issue 3: Build Fails
**Solution**: Clean and rebuild
```bash
mvn clean install -U
```

### Issue 4: Tests Failing
**Solution**: Run tests separately
```bash
mvn clean test
```

---

## 📝 Next Steps

1. ✅ **Completed**: Basic setup and testing
2. 📖 **Read**: Full [API Documentation](API-DOCUMENTATION.md)
3. 🧪 **Explore**: Run unit tests with `mvn test`
4. 🔧 **Customize**: Modify entities and add features
5. 🎨 **Frontend**: Build a UI using React/Angular/Vue

---

## 🆘 Need Help?

- Check the [README.md](README.md) for detailed documentation
- Review [API-DOCUMENTATION.md](API-DOCUMENTATION.md) for all endpoints
- Examine the code in `src/main/java/com/banking/`

---

**Happy Coding! 🎉**
