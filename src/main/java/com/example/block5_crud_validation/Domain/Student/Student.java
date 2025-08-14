package com.example.block5_crud_validation.Domain.Student;

import com.example.block5_crud_validation.Domain.Person.Person;
import com.example.block5_crud_validation.Domain.Subject.Subject;
import com.example.block5_crud_validation.Domain.Teacher.Teacher;
import com.example.block5_crud_validation.Domain.enums.Branch;

import java.util.List;

public class Student {

    private Integer id;
    private Person person;
    private double numHoursWeek;
    private String comments;
    private Teacher teacher;
    private List<Subject> subjects;
    private Branch branch;

    public Student() {
    }

    public Student(Integer id, Person person, String comments, double numHoursWeek, Teacher teacher, Branch branch, List<Subject> subjects) {
        this.id = id;
        this.person = person;
        this.comments = comments;
        this.numHoursWeek = numHoursWeek;
        this.teacher = teacher;
        this.branch = branch;
        this.subjects = subjects;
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

    public double getNumHoursWeek() {
        return numHoursWeek;
    }

    public void setNumHoursWeek(double numHoursWeek) {
        this.numHoursWeek = numHoursWeek;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", person=" + person +
                ", numHoursWeek=" + numHoursWeek +
                ", comments='" + comments + '\'' +
                ", teacher=" + teacher +
                ", subjects=" + subjects +
                ", branch=" + branch +
                '}';
    }
}
