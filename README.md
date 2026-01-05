# Banking Application (REST API)

A simple banking application built with Spring Boot and MySQL.

## Features
- Create account
- Deposit
- Withdraw
- Check balance

## Setup
1. Configure MySQL database
2. Run project with `mvn spring-boot:run`

## API Endpoints
- POST /api/accounts
- PUT /api/accounts/{id}/deposit
- PUT /api/accounts/{id}/withdraw
- GET /api/accounts/{id}/balance
