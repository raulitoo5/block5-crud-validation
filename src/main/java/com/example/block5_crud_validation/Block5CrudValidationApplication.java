package com.example.block5_crud_validation;

import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Repository.PersonRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Block5CrudValidationApplication {

	public static void main(String[] args) {

		ApplicationContext ctx = SpringApplication.run(Block5CrudValidationApplication.class, args);
		PersonRepository personRepo = ctx.getBean(PersonRepository.class);

		List<Person> persons = new ArrayList<>();
		Person person1 = new Person(null, "Alex", 14, "Miajadas");
		Person person2 = new Person(null, "ana", 28, "Barcelona");
		Person person3 = Person.builder()
				.id(null)
				.name("Mario")
				.age(24)
				.city("Madrid")
				.build();

		persons.add(person1);
		persons.add(person2);
		persons.add(person3);

		personRepo.saveAll(persons);
	}

}
