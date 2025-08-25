package com.example.block5_crud_validation;

import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Subject;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Entity.enums.Branch;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.SubjectRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@SpringBootApplication
public class Block5CrudValidationApplication {

	public static void main(String[] args) {

		ApplicationContext ctx = SpringApplication.run(Block5CrudValidationApplication.class, args);

//		PersonRepository personRepo = ctx.getBean(PersonRepository.class);
//		SubjectRepository subjectRepo = ctx.getBean(SubjectRepository.class);
//		StudentRepository studentRepo = ctx.getBean(StudentRepository.class);
//		TeacherRepository teacherRepo = ctx.getBean(TeacherRepository.class);
//
//
//		List<Person> persons = new ArrayList<>();
//		Person person1 = Person.builder()
//				.id(null)
//				.username("mario24")
//				.password("pass123")
//				.name("Mario")
//				.surname("Gómez")
//				.companyEmail("mario.gomez@example.com")
//				.city("Madrid")
//				.active(true)
//				.createdDate(LocalDate.now())
//				.imageUrl("http://example.com/mario.jpg")
//				.terminationDate(null)
//				.build();
//
//		Person person2 = Person.builder()
//				.id(null)
//				.username("laura89")
//				.password("secure456")
//				.name("Laura")
//				.surname("Martínez")
//				.companyEmail("laura.martinez@example.com")
//				.city("Barcelona")
//				.active(false)
//				.createdDate(LocalDate.now())
//				.imageUrl("http://example.com/laura.png")
//				.terminationDate(null)
//				.build();
//
//		Person person3 = Person.builder()
//				.id(null)
//				.username("juanito12")
//				.password("juanpass")
//				.name("Juan")
//				.surname("López")
//				.companyEmail("juan.lopez@example.com")
//				.city("Valencia")
//				.active(true)
//				.createdDate(LocalDate.now())
//				.imageUrl(null)
//				.terminationDate(null)
//				.build();
//
//		persons.add(person1);
//		persons.add(person2);
//		persons.add(person3);
//
//		personRepo.saveAll(persons);
//
//		List<Subject> subjects = new ArrayList<>();
//		Subject subject1 = Subject.builder()
//				.subject("Matemáticas")
//				.comments("Asignatura básica")
//				.initialDate(LocalDate.of(2024, 9, 1))
//				.finishDate(LocalDate.of(2025, 6, 30))
//				.build();
//
//		Subject subject2 = Subject.builder()
//				.subject("Programación Java")
//				.comments("Orientado a backend")
//				.initialDate(LocalDate.of(2024, 9, 1))
//				.finishDate(null)  // opcional
//				.build();
//
//		subjects.add(subject1);
//		subjects.add(subject2);
//
//		subjectRepo.saveAll(subjects);
//
//		Teacher teacher1 = Teacher.builder()
//				.person(person1)
//				.comments("Profesor de matemáticas y programación")
//				.branch("FullStack")
//				.build();
//		teacherRepo.save(teacher1);
//
//		teacherRepo.save(teacher1);
//
//		List<Student> students = new ArrayList<>();
//		Student student1 = Student.builder()
//				.person(person2)
//				.numHoursWeek(20)
//				.comments("Alumno muy aplicado")
//				.teacher(teacher1)
//				.branch(Branch.Front)  // Asumiendo que Branch es un enum
//				.subjects(List.of(subject1, subject2))
//				.build();
//
//		Student student2 = Student.builder()
//				.person(person3)
//				.numHoursWeek(15)
//				.comments(null)
//				.teacher(teacher1)
//				.branch(Branch.Back)
//				.subjects(List.of(subject2))
//				.build();
//
//		students.add(student1);
//		students.add(student2);
//
//		studentRepo.saveAll(students);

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
	}
}

