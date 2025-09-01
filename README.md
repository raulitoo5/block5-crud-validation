# 5. Spring Data Básico
## 🚀 Description

In this project, I have built a Spring Boot application that demonstrates:

Basic CRUD operations using Spring Data JPA with an H2 in-memory database.

Validation and error handling with DTOs, custom exceptions, and structured error responses.

Entity relationships between Person, Student, Teacher, and Subject, with business rules to enforce consistency.

## 🛠️ Technologies Used

Framework: Spring Boot
Build tool: Maven
Language: Java 17
API: Spring Web (REST controllers)
Database: H2 In-Memory Database
Utilites: MapStruct, Postman (testing endpoint), lombok

## 📋 Prerequisites
Before running the project, make sure you have installed:


- Java 17 or higher ✅

- Maven ✅

- Optional: Postman or curl for testing REST endpoints ✅
  

## 💻 Installation

Clone the repository

``` sh
git clone <repository-url>
cd block5-crud-validation
git checkout BusquedasDinamicas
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


✅ Features
5.1 CRUD (Basic Person Management) 👤

 - Entity Person with fields: id, name, age, city.

Endpoints under /persons:

 - POST /persons → Create a person
 - PUT /persons/update → Update by ID (only provided fields)
 - DELETE /persons/{id} → Delete by ID
 - GET /persons/{id} → Find by ID
 - GET /persons/name/{name} → Find by name
 - GET /persons → Get all persons

Returns 404 when a person does not exist.

Business logic implemented in a service layer.

## 5.2 Validation & Error Handling ⚠️

Extended Person model with more realistic fields:

```
id, username, password, name, surname,
companyEmail, personalEmail, city, active,
createdDate, imageUrl, terminationDate
```

Validations applied with annotations:

@NotNull, @Size, @Email, etc.

DTOs used for request validation (@Valid).


Custom exceptions:

 - EntityNotFoundException → returns HTTP 404
 - UnprocessableEntityException → returns HTTP 422

Structured error response (CustomError):

``` json
{
"timestamp": "...",
"httpCode": 422,
"message": "Error message"
}
```

Centralized exception handling with @ControllerAdvice.

Mapping between DTOs and entities handled with MapStruct.

## 5.3 Entity Relationships 🎓

Added three new entities:
- Student

    - @OneToOne with Person

    - numHoursWeek, comments, branch

    - @ManyToOne Teacher


- Teacher
    - @OneToOne with Person
    - comments, branch 

- Subject

    - subject, comments, initialDate, finishDate
    - @ManyToMany Students

Business rules enforced:

A Person can be either Student or Teacher, not both.
A Person with a role cannot be deleted.
A Subject cannot be deleted if it is assigned to students.

Full CRUD endpoints implemented:
/students
/teachers
/subjects

Special endpoints:

 - GET /students/{id}?outputType=simple → Student only
 - GET /students/{id}?outputType=full → Student + Person details


 - GET /persons/{id} → Returns Person with Student/Teacher details and relations


 - Assign/remove subjects to students


 - Query all subjects for a student