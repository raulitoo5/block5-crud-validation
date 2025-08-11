package com.example.block5_crud_validation.Entity;

import com.example.block5_crud_validation.Entity.enums.Branch;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "person_id")
    @ToString.Exclude
    private Person person;

    private double numHoursWeek;
    private String comments;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    @ToString.Exclude
    private Teacher teacher;

    @ManyToMany
    @JoinTable(
            name = "student_subject",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    @ToString.Exclude
    private List<Subject> subjects;

    private Branch branch;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", person=" + person.getId() +
                ", numHoursWeek=" + numHoursWeek +
                ", comments='" + comments + '\'' +
                ", teacher=" + teacher.getId() +
                ", branch=" + branch +
                '}';
    }
}
