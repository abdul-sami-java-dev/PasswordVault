# Password Manager API

A secure and production-ready Password Manager REST API built with Java and Spring Boot. The application allows users to securely store, retrieve, update, and delete website credentials while protecting sensitive data using AES encryption and Spring Security authentication.

## Features

* User Registration and Authentication
* Spring Security Integration
* Role-Based Authorization
* Secure Password Storage with AES Encryption
* CRUD Operations for Stored Credentials
* Store Website Name, URL, and Password
* User-Specific Password Vault
* Spring Data JPA with MySQL/H2
* Exception Handling
* DTO-Based API Responses
* RESTful API Design

## Tech Stack

* Java 21+
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* AES Encryption


## Project Structure

```
src
├── controller
├── service
├── repository
├── model
├── dto
├── config
├── security

```

## API Endpoints

### Authentication

| Method | Endpoint        | Description         |
| ------ | --------------- | ------------------- |
| POST   | /users/register | Register a new user |
| POST   | /login          | Authenticate user   |

### Password Vault

| Method | Endpoint           | Description                 |
| ------ |--------------------| --------------------------- |
| POST   | /vault/addCreds    | Store website credentials   |
| GET    | /vault/viewCreds   | Retrieve stored credentials |


## Security

* Passwords are encrypted before being stored.
* User passwords are hashed using BCrypt.
* Each authenticated user can access only their own stored credentials.
* Spring Security protects all secured endpoints.
* Role-based authorization is implemented using method-level security.

## Encryption

Sensitive website passwords are encrypted using the AES algorithm before being stored in the database. The encrypted values are decrypted only when an authenticated user retrieves their credentials.

## Database

The project uses H2 with Spring Data JPA for persistence.

Entity Relationships:

* User → One-to-Many → PasswordVault

Each user can securely manage multiple website credentials.

## Getting Started

### Clone the Repository

```bash
git clone https://github.com/abdul-sami-java-dev/PasswordVault.git
```

### Navigate to the Project

```bash
cd PasswordVault
```

### Configure Database

Update your `application.properties` file.

```properties
spring.datasource.url=YOUR_DATABASE_URL
spring.datasource.username=YOUR_DATABASE_USERNAME
spring.datasource.password=YOUR_DATABASE_PASSWORD

aes.key=YOUR_32_CHARACTER_AES_KEY
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

## Learning Outcomes

This project demonstrates practical knowledge of:

* Spring Boot
* Spring Security
* REST API Development
* Authentication & Authorization
* AES Encryption
* Spring Data JPA
* MySQL Integration
* Layered Architecture
* DTO Pattern
* Exception Handling
* Clean Code Practices

## Author

**Abdul Sami**

Java Backend Developer

GitHub: https://github.com/abdul-sami-java-dev

LinkedIn: https://linkedin.com/in/abdul-sami-java-developer

## License

This project is OpenSource.
