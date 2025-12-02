# 99-backend-excerscise-test

# Backend Tech Challenge – Microservices System (Spring Boot + PostgreSQL + Docker)

This project implements the **Listing Service**, **User Service**, and **Public API Gateway** as described in the Backend Tech Challenge.  
All services use **Spring Boot**, **REST APIs**, **PostgreSQL (Docker)**, and the Public API communicates internally using **RestTemplate**.

---

## 🚀 Architecture Overview

### 1. **Listing Service**
Handles CRUD and pagination for property listings.

### 2. **User Service**
Manages user creation and retrieval with pagination support.

### 3. **Public API Layer**
Acts as a gateway between external clients and internal microservices.  
Uses **RestTemplate** to call:
- Listing Service  
- User Service  

---

## 🧱 Technologies Used

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- RestTemplate (Internal Service Communication)
- PostgreSQL (Docker)
- Docker Compose
- JUnit + Mockito
- Maven

---

## 📦 Running the Project

### 1. Start PostgreSQL using Docker:
```bash
docker-compose up -d
```

### 2. Start each microservice:
```bash
mvn spring-boot:run
```

Each service should have its own port:
- Listing Service → `localhost:8081`
- User Service → `localhost:8082`
- Public API → `localhost:8080`

---

## 🗂 Project Structure

```
root/
 ├─ listing-service/
 ├─ user-service/
 ├─ public-api/
 ├─ docker-compose.yml
 └─ README.md
```

---

## 📘 API Summary

---

### 🔹 **Listing Service**

#### GET `/listings`
Query params:
- `page_num` (default 1)
- `page_size` (default 10)
- `user_id` (optional)

#### POST `/listings`
Form Data:
```
user_id
listing_type (rent|sale)
price (>0)
```

---

### 🔹 **User Service**

#### GET `/users`
Query params:
- `page_num`
- `page_size`

#### GET `/users/{id}`

#### POST `/users`
Form Data:
```
name
```

---

### 🔹 **Public API**

#### GET `/public-api/listings`
Returns listings including embedded user data.

#### POST `/public-api/users`
JSON body:
```json
{ "name": "Example User" }
```

#### POST `/public-api/listings`
JSON body:
```json
{
  "user_id": 1,
  "listing_type": "rent",
  "price": 5000
}
```

---

## 🧪 Unit Tests

Each service contains full:
- Service layer tests (Mockito)
- Controller layer tests (MockMvc)

---

## 🐳 Docker Setup

`docker-compose.yml` includes:
- Listing DB
- User DB

Each service connects to its own database.

---

## 📝 Notes

- All timestamps use **microseconds** as required.
- Pagination matches challenge rules.
- Public API strictly uses **internal REST calls**, no DB access allowed.

---

## 📄 License

Free to use for interview assessment purposes.
