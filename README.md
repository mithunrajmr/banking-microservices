# 🏦 Banking Microservices System

A Spring Boot microservices-based banking project built with **Customer Service**, **Account Service**, and **Transaction Service**.

This project demonstrates CRUD operations, layered architecture, database-per-service design, inter-service communication using `RestTemplate`, and API testing using Swagger/Postman.

---

## 📌 Project Overview

The Banking Microservices System contains three independent Spring Boot applications:

- **Customer Service** - manages customer details
- **Account Service** - manages bank accounts and validates customers using Customer Service
- **Transaction Service** - manages transactions and validates accounts using Account Service

Each service has its own database and runs on a separate port.

---

## 🧱 Architecture

```text
banking-microservices/
│
├── customer-service
│   ├── Customer CRUD
│   ├── MySQL Database: customer_db
│   └── Port: 8081
│
├── account-service
│   ├── Account CRUD
│   ├── Calls customer-service using RestTemplate
│   ├── MySQL Database: account_db
│   └── Port: 8082
│
└── transaction-service
    ├── Transaction CRUD
    ├── Calls account-service using RestTemplate
    ├── MySQL Database: transaction_db
    └── Port: 8083
```

---

## 🔁 Inter-Service Communication

### Account Service → Customer Service

Before creating an account, Account Service checks whether the customer exists.

```text
account-service calls customer-service
GET http://localhost:8081/api/customers/{customerId}
```

### Transaction Service → Account Service

Before creating a transaction, Transaction Service checks whether the account exists.

```text
transaction-service calls account-service
GET http://localhost:8082/api/accounts/{accountId}
```

---

## 🛠️ Technologies Used

- Java 17 / Java 21 compatible
- Spring Boot 3.5.14
- Spring Web
- Spring Data JPA
- MySQL
- RestTemplate
- Swagger/OpenAPI
- Maven
- STS 4
- Postman

---

## 🗄️ Databases

Create these databases in MySQL before running the services:

```sql
CREATE DATABASE customer_db;
CREATE DATABASE account_db;
CREATE DATABASE transaction_db;
```

---

## 🚀 Service Ports

| Service | Port | Base URL |
|---|---:|---|
| Customer Service | 8081 | http://localhost:8081 |
| Account Service | 8082 | http://localhost:8082 |
| Transaction Service | 8083 | http://localhost:8083 |

---

## 📂 Common Project Structure

Each microservice follows this structure:

```text
src/main/java/com/bank/{service-name}
│
├── controller
├── dto
├── entity
├── exception
├── repository
├── service
└── config
```

> Note: `config` package is used in Account Service and Transaction Service for `RestTemplateConfig`.

---

## ▶️ Run Order

Run the services in this order:

```text
1. customer-service      → http://localhost:8081
2. account-service       → http://localhost:8082
3. transaction-service   → http://localhost:8083
```

Reason:

- Account Service depends on Customer Service for customer validation.
- Transaction Service depends on Account Service for account validation.

---

## 📘 Swagger URLs

After running all services, open these links in browser:

```text
Customer Service Swagger:
http://localhost:8081/swagger-ui/index.html

Account Service Swagger:
http://localhost:8082/swagger-ui/index.html

Transaction Service Swagger:
http://localhost:8083/swagger-ui/index.html
```

---

## 📮 API Endpoints

### Customer Service APIs

Base URL:

```text
http://localhost:8081/api/customers
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers` | Create customer |
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{customerId}` | Get customer by ID |
| PUT | `/api/customers/{customerId}` | Update customer |
| DELETE | `/api/customers/{customerId}` | Delete customer |

Sample Create Customer Request:

```json
{
  "name": "Mithun",
  "email": "mithun@gmail.com",
  "phone": "9876543210",
  "address": "Bengaluru"
}
```

---

### Account Service APIs

Base URL:

```text
http://localhost:8082/api/accounts
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/accounts` | Create account |
| GET | `/api/accounts` | Get all accounts |
| GET | `/api/accounts/{accountId}` | Get account by ID |
| GET | `/api/accounts/customer/{customerId}` | Get accounts by customer ID |
| PUT | `/api/accounts/{accountId}` | Update account |
| DELETE | `/api/accounts/{accountId}` | Delete account |

Sample Create Account Request:

```json
{
  "customerId": 1,
  "accountNumber": "ACC1001",
  "accountType": "SAVINGS",
  "balance": 5000,
  "status": "ACTIVE"
}
```

---

### Transaction Service APIs

Base URL:

```text
http://localhost:8083/api/transactions
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/transactions` | Create transaction |
| GET | `/api/transactions` | Get all transactions |
| GET | `/api/transactions/{transactionId}` | Get transaction by ID |
| GET | `/api/transactions/account/{accountId}` | Get transactions by account ID |
| DELETE | `/api/transactions/{transactionId}` | Delete transaction |

Sample Create Transaction Request:

```json
{
  "accountId": 1,
  "transactionType": "DEPOSIT",
  "amount": 2000
}
```

---

## ✅ Testing Flow

Use this order while testing in Postman or Swagger:

```text
1. Create customer
2. Get customer by ID
3. Create account using customerId
4. Get account by ID
5. Create transaction using accountId
6. Get transactions
```

---

## 🧪 Negative Test Cases

### Create account with invalid customer ID

```json
{
  "customerId": 999,
  "accountNumber": "ACC9999",
  "accountType": "SAVINGS",
  "balance": 5000,
  "status": "ACTIVE"
}
```

Expected response:

```text
Customer not found with id: 999
```

### Create transaction with invalid account ID

```json
{
  "accountId": 999,
  "transactionType": "DEPOSIT",
  "amount": 2000
}
```

Expected response:

```text
Account not found with id: 999
```

---

## 🧠 Key Concepts Demonstrated

- Microservices architecture
- CRUD operations
- Layered architecture
- DTO usage
- Entity and Repository pattern
- Service layer business logic
- Exception handling using `@RestControllerAdvice`
- MySQL database integration
- Inter-service communication using `RestTemplate`
- Swagger API documentation
- Postman testing

---

## 📌 Why Banking Domain?

Banking domain clearly shows real-world microservice separation:

- Customers are managed separately.
- Accounts belong to customers.
- Transactions belong to accounts.
- Services communicate only when needed.

This makes the project simple, practical, and suitable for demonstrating microservices concepts.

---

## 👨‍💻 Author

**Mithun Raj M R**

---

## 📄 Note

This project was created as part of a Spring Boot microservices assignment. The main focus is on building three independent services with CRUD operations, database integration, Swagger testing, and RestTemplate-based communication.
