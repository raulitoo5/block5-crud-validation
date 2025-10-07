# 5. Spring Data Básico
## 🚀 Description

This project implements user authentication and authorization in a Spring Boot application 
using JSON Web Tokens (JWT). The authentication system is built upon the Person entity, 
which is extended to include an admin field. Based on this field, users are granted 
access to various endpoints according to their roles.

## 🛠️ Technologies Used

Framework: Spring Boot
Build tool: Maven
Language: Java 17
API: Spring security
JWT Library: jjwt
Database: H2 In-Memory Database
Utilites: MapStruct, Postman (testing endpoint), lombok

## 📋 Prerequisites
Before running the project, make sure you have installed:


- Java 17 or higher ✅

- Maven ✅

- Optional: Postman or swagger for testing REST endpoints ✅
  

## 💻 Installation

Clone the repository

``` sh
git clone <repository-url>
cd block5-crud-validation
git checkout security
```

Build the project
 ``` sh
mvn clean install
```

Run the application

 ``` sh
mvn spring-boot:run
 ```

The application will start at:

 - http://localhost:8080

 - H2 Console (optional): http://localhost:8080/h2-console

## 🔐 Functional Requirements

Extend the Person entity with the field admin (boolean).

Create two endpoints:
```
POST /register: Registers a new person and returns a signed JWT containing user information and role.

POST /login: Receives a username and password, returns a signed JWT containing user information and role.
```

In both cases, the returned token will be signed and contain sufficient information to 
verify the user's role (whether they are an admin or not). The registered user must be 
persisted in the database.

