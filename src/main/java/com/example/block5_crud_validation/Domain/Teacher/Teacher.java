package com.example.block5_crud_validation.Domain.Teacher;
import com.example.block5_crud_validation.Domain.Person.Person;
import com.example.block5_crud_validation.Domain.Student.Student;
import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;

import java.util.List;

public class Teacher {

    private Integer id;
    private Person person;
    private String comments;
    private String branch;
    private List<Student> students;

    public Teacher() {
    }

    public Teacher(Integer id, Person person, String comments, String branch, List<Student> students) {
        this.id = id;
        this.person = person;
        this.comments = comments;
        this.branch = branch;
        this.students = students;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", person=" + person +
                ", comments='" + comments + '\'' +
                ", branch='" + branch + '\'' +
                ", students=" + students +
                '}';
    }
}
