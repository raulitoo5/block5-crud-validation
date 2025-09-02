package com.example.block5_crud_validation;

import com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student.StudentJpa;
import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;
import com.example.block5_crud_validation.Infraestructure.Student.Jpa.StudentRepositoryJpa;
import com.example.block5_crud_validation.Infraestructure.Subject.Jpa.Subject.SubjectJpa;
import com.example.block5_crud_validation.Infraestructure.Subject.Jpa.SubjectRepositoryJpa;
import com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.Teacher.TeacherJpa;
import com.example.block5_crud_validation.Domain.enums.Branch;
import com.example.block5_crud_validation.Infraestructure.Person.Jpa.PersonRepositoryJpa;
import com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.TeacherRepositoryJpa;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Block5CrudValidationApplication {

	public static void main(String[] args) {

		ApplicationContext ctx = SpringApplication.run(Block5CrudValidationApplication.class, args);
		PersonRepositoryJpa personRepo = ctx.getBean(PersonRepositoryJpa.class);
		SubjectRepositoryJpa subjectRepo = ctx.getBean(SubjectRepositoryJpa.class);
		StudentRepositoryJpa studentRepo = ctx.getBean(StudentRepositoryJpa.class);
		TeacherRepositoryJpa teacherRepo = ctx.getBean(TeacherRepositoryJpa.class);

		List<PersonJpa> personJpas = new ArrayList<>();
		PersonJpa personJpa1 = PersonJpa.builder()
				.id(null)
				.username("mario24")
				.password("pass123")
				.name("Mario")
				.surname("Gómez")
				.companyEmail("mario.gomez@example.com")
				.city("Madrid")
				.active(true)
				.createdDate(LocalDate.now())
				.imageUrl("http://example.com/mario.jpg")
				.terminationDate(null)
				.build();

		PersonJpa personJpa2 = PersonJpa.builder()
				.id(null)
				.username("laura89")
				.password("secure456")
				.name("Laura")
				.surname("Martínez")
				.companyEmail("laura.martinez@example.com")
				.city("Barcelona")
				.active(false)
				.createdDate(LocalDate.now())
				.imageUrl("http://example.com/laura.png")
				.terminationDate(null)
				.build();

		PersonJpa personJpa3 = PersonJpa.builder()
				.id(null)
				.username("juanito12")
				.password("juanpass")
				.name("Juan")
				.surname("López")
				.companyEmail("juan.lopez@example.com")
				.city("Valencia")
				.active(true)
				.createdDate(LocalDate.now())
				.imageUrl(null)
				.terminationDate(null)
				.build();

		personJpas.add(personJpa1);
		personJpas.add(personJpa2);
		personJpas.add(personJpa3);

		personRepo.saveAll(personJpas);

		List<SubjectJpa> subjectJpas = new ArrayList<>();
		SubjectJpa subjectJpa1 = SubjectJpa.builder()
				.subject("Matemáticas")
				.comments("Asignatura básica")
				.initialDate(LocalDate.of(2024, 9, 1))
				.finishDate(LocalDate.of(2025, 6, 30))
				.build();

		SubjectJpa subjectJpa2 = SubjectJpa.builder()
				.subject("Programación Java")
				.comments("Orientado a backend")
				.initialDate(LocalDate.of(2024, 9, 1))
				.finishDate(null)  // opcional
				.build();

		subjectJpas.add(subjectJpa1);
		subjectJpas.add(subjectJpa2);

		subjectRepo.saveAll(subjectJpas);

		TeacherJpa teacherJpa1 = TeacherJpa.builder()
				.personJpa(personJpa1)
				.comments("Profesor de matemáticas y programación")
				.branch("FullStack")
				.build();
		teacherRepo.save(teacherJpa1);

		teacherRepo.save(teacherJpa1);

		List<StudentJpa> studentJpas = new ArrayList<>();
		StudentJpa studentJpa1 = StudentJpa.builder()
				.personJpa(personJpa2)
				.numHoursWeek(20)
				.comments("Alumno muy aplicado")
				.teacherJpa(teacherJpa1)
				.branch(Branch.Front)  // Asumiendo que Branch es un enum
				.subjectsJpa(List.of(subjectJpa1, subjectJpa2))
				.build();

		StudentJpa studentJpa2 = StudentJpa.builder()
				.personJpa(personJpa3)
				.numHoursWeek(15)
				.comments(null)
				.teacherJpa(teacherJpa1)
				.branch(Branch.Back)
				.subjectsJpa(List.of(subjectJpa2))
				.build();

		studentJpas.add(studentJpa1);
		studentJpas.add(studentJpa2);

		studentRepo.saveAll(studentJpas);
	}
}