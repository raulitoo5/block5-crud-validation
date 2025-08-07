package com.example.block5_crud_validation;

import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Repository.PersonRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@SpringBootApplication
public class Block5CrudValidationApplication {

	public static void main(String[] args) {

		ApplicationContext ctx = SpringApplication.run(Block5CrudValidationApplication.class, args);
		PersonRepository personRepo = ctx.getBean(PersonRepository.class);

		List<Person> persons = new ArrayList<>();
		Person person1 = Person.builder()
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

		Person person2 = Person.builder()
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

		Person person3 = Person.builder()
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

		persons.add(person1);
		persons.add(person2);
		persons.add(person3);

		personRepo.saveAll(persons);
	}
}