package com.example.block5_crud_validation.Infraestructure.Subject.Jpa.Subject;

import com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student.StudentJpa;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Table(name="Subject")
public class SubjectJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;

    @ManyToMany(mappedBy = "subjectsJpa")
    @ToString.Exclude
    private List<StudentJpa> studentsJpa;

    @Override
    public String toString() {
        return "Subject{" +
                "id=" + id +
                ", subject='" + subject + '\'' +
                ", comments='" + comments + '\'' +
                ", initialDate=" + initialDate +
                ", finishDate=" + finishDate +
                ", students=" + studentsJpa +
                '}';
    }
}
