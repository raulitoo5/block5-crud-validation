# 10. Spring Data Advanced
## 🚀 Description

In this project, I extended the existing block5-crud-validation application by implementing dynamic search functionality for the Person entity.
Using CriteriaBuilder, I created an endpoint that allows filtering Person records by multiple optional fields and supports dynamic ordering.
This allows combining filters such as username, name, surname, and creation dates in a flexible way.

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
mvn clean install -DskipTests
```

Run the application

 ``` sh
mvn spring-boot:run -DskipTests
 ```

The application will start at:

 - http://localhost:8080

 - H2 Console (optional): http://localhost:8080/h2-console


✅ Features
Dynamic Search Endpoint

URL: /persons/order

HTTP Method: GET

Controller: PersonController

Service Method: PersonService.findPersonByParam(HashMap<String, Object> data)

The endpoint accepts optional query parameters:

| Parameter         | Description                                      |
|------------------|--------------------------------------------------|
| `user`           | Filter by username (exact match)                |
| `name`           | Filter by name (case-insensitive, partial match)|
| `surname`        | Filter by surname (case-insensitive, partial match)|
| `createdDateFrom`| Filter by creation date >= this date            |
| `createdDateTo`  | Filter by termination date <= this date         |
| `orderBy`        | Field to order results (`username` or `name`)   |


All filters are optional. You can combine any of them.

The endpoint dynamically generates the query using CriteriaBuilder and Predicates.

Returns a list of SimpleOutputPersonDto objects.

Example Requests

Filter by username:

GET http://localhost:8080/persons/order?user=mario24


Filter by name and order by username:

GET http://localhost:8080/persons/order?name=Juan&orderBy=username


🔧 Implementation Notes

 - The service uses a HashMap<String, Object> to store filter parameters dynamically.

 - Predicates are added to the query only for parameters that are present.

 - String filters use cb.like(cb.lower(...)) to make searches case-insensitive.

 - Ordering is applied dynamically based on the orderBy parameter.

 - The method returns a DTO list instead of entities directly, following best practices.


10.2 Pagination

 - Size: is the param that selects how many persons are going to be shown by page
 - Page: is the param that selects the page to show

For example if the database contains 30 people and we set size=6 and page=3,
the query will return the third group of 6 results (records 12–17).

Note: page numbering starts at 0. In this example, valid pages are 0 to 4.

Example Requests

Filter results by username, displaying page 1 (really is page 2 because page 1 is page=0) 
with a default page size of 10

GET http://localhost:8080/persons/order?user=mario24&page=1

Filter results by username, displaying page 1
with a default page size of 3

GET http://localhost:8080/persons/order?user=mario24&page=0&size=3

MEJORAS:
SI NO ENCUENTRA USUARIOS ENVIAR NOT FOUND EXCEPCTION. REVISAR TODO ESTO