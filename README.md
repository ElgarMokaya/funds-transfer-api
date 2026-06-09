# Fund Transfer Service

## Overview

Spring Boot REST API for customer creation, fund transfers and balance enquiry.

##  API Testing (Postman)

A Postman collection is included in this project to help you test the API endpoints easily.

* **Location:** You can find the JSON file in the root directory under the `postman collection` folder.
* **File Path:** `./postman collection/`


## Technologies

* Java 17
* Spring Boot 3
* PostgreSQL
* Maven
* Spring Data JPA
* MapStruct
* Lombok
* JUnit 5
* Mockito

---

## Running the Application

### Clone

git clone <repository-url>

### Database

Create PostgreSQL database:

CREATE DATABASE fund_transfer_db;

### Configure

Update application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/fund_transfer_db

spring.datasource.username=postgres

spring.datasource.password=password

### Start

mvn spring-boot:run

---

## API Endpoints

### Create Customer

POST http://localhost:8080/api/v1/customers

Request:

{
"name":"Elgar Mokaya",
"accountNumber":"011086433879",
"email":"elgarm32@gmail.com",
"phoneNumber":"0745785421",
"balance":5000
}

---

### Transfer Funds

POST http://localhost:8080/api/v1/transactions

Request:

{
"fromAccount":"011086433879",
"toAccount":"ACC1002",
"amount":1000
}

---

### Check Balance

GET /api/customers/{accountNumber}/balance

Example:

GET http://localhost:8080/api/v1/customers/ACC1002/balance

---

## Validation

* Unique account number
* Valid email format
* Valid phone number format
* Positive transfer amount
* Sufficient balance check
* Sender and receiver cannot be the same account

---

## Testing

Run:

mvn test
