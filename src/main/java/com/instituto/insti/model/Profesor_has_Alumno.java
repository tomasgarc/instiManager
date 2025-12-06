package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Profesor_has_Alumno")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profesor_has_Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // clave artificial para simplificar

    @ManyToOne
    @JoinColumn(name = "Profesor_idProfesor")
    private Profesor profesor;

    @ManyToOne
    @JoinColumn(name = "Alumno_idAlumno")
    private Alumno alumno;
}