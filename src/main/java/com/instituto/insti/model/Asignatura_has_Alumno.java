package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Asignatura_has_Alumno")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asignatura_has_Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "Asignatura_idAsignatura")
    private Asignatura asignatura;

    @ManyToOne
    @JoinColumn(name = "Alumno_idAlumno")
    private Alumno alumno;
}