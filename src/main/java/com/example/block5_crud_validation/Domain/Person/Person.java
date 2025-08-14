package com.example.block5_crud_validation.Domain.Person;

import com.example.block5_crud_validation.Domain.Student.Student;
import com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.Teacher.TeacherJpa;

import java.time.LocalDate;

public class Person {

    private Integer id;
    private String username;
    private String password;
    private String name;
    private String surname;
    private String companyEmail;
    private String city;
    private boolean active;
    private LocalDate createdDate;
    private String imageUrl;
    private LocalDate terminationDate;
    private Student student;
    private TeacherJpa teacherJpa;

    public Person() {
    }

    public Person(String username, String password, Integer id, String name, String surname, String companyEmail, String city, boolean active, LocalDate createdDate, String imageUrl, Student student, LocalDate terminationDate, TeacherJpa teacherJpa) {
        this.username = username;
        this.password = password;
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.companyEmail = companyEmail;
        this.city = city;
        this.active = active;
        this.createdDate = createdDate;
        this.imageUrl = imageUrl;
        this.student = student;
        this.terminationDate = terminationDate;
        this.teacherJpa = teacherJpa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getCompanyEmail() {
        return companyEmail;
    }

    public void setCompanyEmail(String companyEmail) {
        this.companyEmail = companyEmail;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public LocalDate getTerminationDate() {
        return terminationDate;
    }

    public void setTerminationDate(LocalDate terminationDate) {
        this.terminationDate = terminationDate;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public TeacherJpa getTeacher() {
        return teacherJpa;
    }

    public void setTeacher(TeacherJpa teacherJpa) {
        this.teacherJpa = teacherJpa;
    }
}
