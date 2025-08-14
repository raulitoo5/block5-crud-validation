package com.example.block5_crud_validation.Domain.Subject;


import com.example.block5_crud_validation.Domain.Student.Student;

import java.time.LocalDate;
import java.util.List;

public class Subject {

    private Integer id;
    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;
    private List<Student> students;

    public Subject() {
    }

    public Subject(Integer id, String comments, String subject, LocalDate initialDate, LocalDate finishDate, List<Student> students) {
        this.id = id;
        this.comments = comments;
        this.subject = subject;
        this.initialDate = initialDate;
        this.finishDate = finishDate;
        this.students = students;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public LocalDate getFinishDate() {
        return finishDate;
    }

    public void setFinishDate(LocalDate finishDate) {
        this.finishDate = finishDate;
    }

    public LocalDate getInitialDate() {
        return initialDate;
    }

    public void setInitialDate(LocalDate initialDate) {
        this.initialDate = initialDate;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Subject{" +
                "id=" + id +
                ", subject='" + subject + '\'' +
                ", comments='" + comments + '\'' +
                ", initialDate=" + initialDate +
                ", finishDate=" + finishDate +
                ", students=" + students +
                '}';
    }
}
