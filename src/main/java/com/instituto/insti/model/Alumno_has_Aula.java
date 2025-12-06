package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Alumno_has_Aula")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alumno_has_Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "Alumno_idAlumno")
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name = "Aula_idAula")
    private Aula aula;

    @ManyToOne
    @JoinColumn(name = "Aula_Instituto_idInstituto")
    private Instituto instituto;

    @ManyToOne
    @JoinColumn(name = "Aula_Instituto_Director_idDirector")
    private Director director;

    @ManyToOne
    @JoinColumn(name = "Aula_Instituto_Conserje_idConserje")
    private Conserje conserje;
}