# 9.1 CORS

## Description

In this exercise, I extended the block5-crud-validation project by configuring 
CORS (Cross-Origin Resource Sharing) for the Person resource.
The goal was to allow external web clients to send and retrieve data from the 
backend while keeping origins restricted for security.

## Technologies Used 🛠️
 - Java 17
 - Spring Boot 3
 - Spring Web MVC
 - Maven
 - CodePen

## 💻 Installation
### Clone the repository

```sh
git clone <repository-url>
cd block5-crud-validation
git checkout CORS
```

### Build the project

```sh
mvn clean install
```

### Run the application
```sh
mvn spring-boot:run
```

The API will be available at:
```
http://localhost:8080
```

You have to use the CodePen frontend to interact with the backend.