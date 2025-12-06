package com.instituto.insti.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Asignatura")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asignatura {

    @Id
    private Integer idAsignatura;

    @Column(length = 45, nullable = false)
    private String nombreAsignatura;
}