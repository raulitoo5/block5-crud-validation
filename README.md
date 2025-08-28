# Block7 – Docker 🐳

## Description
This project extends the **block5-crud-validation** application (CRUD with Person, validations, and entity relationships) by running it inside Docker containers.  
Both the **Spring Boot application** and the **PostgreSQL database** are containerized and connected through an internal Docker network.  

## Technologies Used 🛠️

 - Java 17
 - Spring Boot 3
 - PostgreSQL
 - Docker
 - Docker Compose (optional)

## 📋Prerequisites
Before running the project, make sure you have installed:


 - Java 17 or higher ✅
 - Maven ✅
 - Docker

## 💻 Installation
Clone the repository

``` sh
git clone <repository-url>
cd block5-crud-validation
git checkout docker
```

```sh
mvn clean install
```

```sh
mvn spring-boot:run
```

## Run docker

1. Build the Docker image for the app:
```sh
docker build -t block5-crud-app .
```

2. Create a Docker network (only once):
```sh
docker network create mynetwork
```

3. Run containers 
 - PostgreSQL Container (without exposing port)
   docker run --network mynetwork --name postgres_test
   -e POSTGRES_USER=postgres 
   -e POSTGRES_PASSWORD=contrasena
   -e POSTGRES_DB=test 
   postgres

 - Spring boot Application Container
   docker run --network mynetwork --name app_container -p 8080:8080 block5-crud-app

## Verification ✅

Access the API from host:

http://localhost:8080/persons

Works via Postman or browser.

PostgreSQL is not accessible from host (PgAdmin/DBeaver cannot connect).

If PostgreSQL container is stopped, the app fails to connect (expected).


## DOCKER-COMPOSE (OPTIONAL PART)

First you have to build:

``` sh
docker-compose build
```

Then, you have to run the docker-compose:
``` sh
docker-compose up
```
