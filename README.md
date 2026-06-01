# Bookshop API

A RESTful backend for a simple bookshop: users can browse books and place orders.

## Features
- User registration/login
- Browse/search books
- Place an order for selected books
- Order status tracking (e.g., CREATED, PAID, SHIPPED)
- Clean layered architecture (controller/service/repository)

## Tech Stack
- Java + Spring Boot
- Spring Data JPA / Hibernate
- Database: Sqlite
- Build: Maven

## Project Structure
Typical package layout:
- `controller/` REST endpoints
- `service/` business logic
- `repository/` data access layer
- `model/entity/` JPA entities
- `model/dto/` DTOs for API contracts
- `exception/` custom exceptions & handlers
- `config/` configuration beans

## Getting Started

### Prerequisites
- Java 17+ 
- Maven
- Sqlite DB access

### Run Locally
1. Clone:
```bash
   git clone https://github.com/<your-username>/bookshop-api.git
   cd bookshop-api
   
