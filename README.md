# Block8 – Advanced JUnit Testing 🧪

## Description
In this exercise, I extended the **block5-crud-validation** project by adding **unit and integration tests** for the `Person` entity CRUD operations.  
The goal is to cover significant parts of the service logic and analyze the results with **SonarQube** for code quality metrics.

## Technologies Used 🛠️
- Java 17
- Spring Boot 3
- JUnit 5
- Mockito
- H2 Database (in-memory for tests)
- Maven
- Docker (for SonarQube)


## Testing Structure
### Unit Tests
- Test service methods without connecting to the database.
- Use **Mockito** to mock repositories and dependencies.  

## SonarQube Analysis 🔍

### 1. Start SonarQube with Docker

```bash
docker run -d --name sonar -p 9000:9000 sonarqube
```

Access the dashboard at http://localhost:9000

Create a personal token for authentication.

2. Configure SonarQube in Maven
   mvn clean verify sonar:sonar
   -Dsonar.projectKey=block5-crud-validation
   -Dsonar.host.url=http://localhost:9000
   -Dsonar.login=<your_personal_token>

## How to Run Tests ✅
### Unit Tests

```sh
mvn test
```


## PERSONAL NOTES

In this project I have an application.properties file where the data base is stored in a physique file
and also I have an application-test file, which is the one executed executes when we run tests.
In this file the database is in memory.
To run the project in production mode (normal mode with the physical data base) we have to go to the main file and click on run in the IDE.
To run the project in test mode we have to do it through Maven. In the Maven terminal we have to execute: mvn test.
In order for this to work correctly I also had to use @ActiveProfiles("test") annotation.

### SonarQube
At first, the test gave me 0% of coverage. This was happening because I didn´t have 
Jacoco (Java Code Coverage) configured. To fix this I just had to add the plugin in the pom.xml file.

