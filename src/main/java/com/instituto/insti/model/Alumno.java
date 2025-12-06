package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Alumno")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alumno {

    @Id
    private Integer idAlumno;

    @Column(length = 45, nullable = false)
    private String nombreA;
}