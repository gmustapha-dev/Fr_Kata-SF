# Carrefour Payment Kata

## 🧠 Overview

This project implements a payment calculation system allowing customers to view available payment options based on their order amount.

It includes:
- **Spring Boot backend (Java 25)**
- **React frontend (Vite + TypeScript)**
- **Docker Compose setup for easy execution**

---

## ⚙️ Features (MVP)

### Payment Options

- **3 installments**
  - No fees
- **4 installments**
  - +5% fee applied to total
- **Bank transfer**
  - Flat +1€ fee

### Business Rule

- Installments are available **only if amount ≥ configurable threshold**

---

## 🧱 Architecture

### Backend

- **Controller → Service → Strategy → Factory**
- Strategy Pattern used for payment behaviors
- Configuration externalized

### Frontend

- React + TypeScript

---

## 📦 Backend Tech Stack

- Java 25
- Spring Boot
- Maven
- JUnit 5 + AssertJ

---

## 🌐 Frontend Tech Stack

- React (Vite)
- TypeScript
- Fetch API

---

## 🔧 Configuration

### Backend

`application-dev.yml`

```yaml
payment:
  min-amount: 100
```

---

### Frontend

#### Local (`.env`)

```env
VITE_API_URL=http://localhost:8080/api
```

---

#### Docker override

Set via Docker build args:

```yaml
VITE_API_URL=http://backend:8080/api
```

---

## 🐳 Run with Docker

###  Run all services

```bash
docker compose up --build
```

---

### Access

- Frontend → http://localhost:3000  
- Backend → http://localhost:8080  

---

## 🧪 Run Locally (Without Docker)

### Backend

```bash
cd backend
mvn spring-boot:run
```

---

### Frontend

```bash
cd frontend
npm install
npm run dev
```

---

## 📡 API

### Endpoint

```http
GET /api/payments?amount=200
```

---

### Example Response

```json
[
  {
    "option": "BANK_TRANSFER",
    "totalAmount": 201,
    "schedule": [
      {
        "installmentNumber": 1,
        "amount": 201,
        "dueDate": "2026-01-01"
      }
    ]
  }
]
```

---

## 🧪 Testing

- Unit tests cover:
  - Strategy factory mapping
  - Business rules in service
  - Fee calculations
  - Installment generation

---

## 🌐 CORS

Global configuration allows all origins for MVP:

```java
.allowedOriginPatterns("*")
```

> In production, this should be restricted.

---


## ⚡ Assumptions

- Minimum amount threshold = configurable
- Payments are split into equal installments
- Dates are monthly intervals starting today
- No persistence required (stateless service)

---

## 🚀 Possible Improvements

- Add validation layer
- Add Swagger/OpenAPI documentation
- Add error handling UI
- Persist payment simulations
- Secure CORS configuration
- integration tests

---

