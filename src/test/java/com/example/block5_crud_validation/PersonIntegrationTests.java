//package com.example.block5_crud_validation;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.server.LocalServerPort;
//import org.springframework.test.annotation.DirtiesContext;
//import org.springframework.test.context.ActiveProfiles;
//
//import static io.restassured.RestAssured.given;
//import static org.hamcrest.Matchers.equalTo;
//import static org.hamcrest.Matchers.is;
//
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
//@ActiveProfiles("test")
//public class PersonTest {
//
//    @LocalServerPort
//    private int port;
//
//    @Test
//    void savePersonTest(){
//        // The triple quotes """ define a text block in Java.
//        // Text blocks allow writing multiline strings without needing \n.
//        String validPersonJson = """
//            {
//                "username": "usuario1",
//                "password": "123456",
//                "name": "Juan",
//                "surname": "Pérez",
//                "companyEmail": "juan@empresa.com",
//                "city": "Madrid",
//                "active": true,
//                "createdDate": "2025-08-19"
//            }
//            """;
//        String response =
//        given()
//                .port(port)
//                .contentType("application/json")
//                .body(validPersonJson)
//                .when()
//                    .post("/persons")
//                .then()
//                    .statusCode(201)
//                .extract()
//                .asString();
//
//        System.out.println("el error es: " + response);
//
//    }
//
//    @Test
//    void updatePersonTest(){
//        String validUpdatePersonJson = """
//            {
//                "id": 1,
//                "username": "usuarioModificado",
//                "password": "nuevaPass",
//                "name": "Carlos",
//                "surname": "García",
//                "city": "Barcelona",
//                "imageUrl": "http://imagen.com/avatar.png"
//            }
//            """;
//        given()
//                .port(port)
//                .contentType("application/json")
//                .body(validUpdatePersonJson)
//                .when()
//                    .put("/persons/update")
//                .then()
//                    .statusCode(200)
//                    .body("username", is("usuarioModificado"))
//                    .body("name", is("Carlos"))
//                    .body("surname", is("García"))
//                    .body("city", is("Barcelona"))
//                    .body("imageUrl", is("http://imagen.com/avatar.png"))
//                    .log().all();
//    }
//
//    @Test
//    void deletePersonTest(){
//        int idToDelete = 2;
//
//        given()
//                .port(port)
//                .when()
//                .delete("/persons/delete/{id}", idToDelete)
//                .then()
//                    .statusCode(200)
//                    .body(equalTo("true"))
//                    .log().all();
//    }
//
//    @Test
//    void getPersonByNameTest(){
//        String name = "Mario";
//
//        given()
//                .port(port)
//                .when()
//                .get("/persons/name/{name}", name)
//                .then()
//                .statusCode(200)
//                .body("username", is("usuarioModificado"))
//                .body("name", is("Mario"))
//                .body("surname", is("Gómez"))
//                .body("city", is("Madrid"))
//                .body("imageUrl", is("http://example.com/mario.jpg"))
//                .log().all();
//    }
//}
