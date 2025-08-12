package com.example.block5_crud_validation.Entity;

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
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;

    @ManyToMany(mappedBy = "subjects")
    @ToString.Exclude
    private List<Student> students;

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
