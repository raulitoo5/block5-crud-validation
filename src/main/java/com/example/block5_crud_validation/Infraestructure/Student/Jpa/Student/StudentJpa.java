package com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student;

import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;
import com.example.block5_crud_validation.Infraestructure.Subject.Jpa.Subject.SubjectJpa;
import com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.Teacher.TeacherJpa;
import com.example.block5_crud_validation.Domain.enums.Branch;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Student")
public class StudentJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "person_id")
    @ToString.Exclude
    private PersonJpa personJpa;

    private double numHoursWeek;
    private String comments;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    @ToString.Exclude
    private TeacherJpa teacherJpa;

    @ManyToMany
    @JoinTable(
            name = "student_subject",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    @ToString.Exclude
    private List<SubjectJpa> subjectsJpa;

    private Branch branch;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", person=" + personJpa.getId() +
                ", numHoursWeek=" + numHoursWeek +
                ", comments='" + comments + '\'' +
                ", teacher=" + teacherJpa.getId() +
                ", branch=" + branch +
                '}';
    }
}
