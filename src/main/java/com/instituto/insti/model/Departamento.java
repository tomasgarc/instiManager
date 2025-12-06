package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Departamento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Departamento {

    @Id
    private Integer idDepartamento;

    @Column(length = 45, nullable = false)
    private String nombreDepartamento;

    @ManyToOne
    @JoinColumn(name = "Instituto_idInstituto")
    private Instituto instituto;

    @ManyToOne
    @JoinColumn(name = "Instituto_Director_idDirector")
    private Director director;

    @ManyToOne
    @JoinColumn(name = "Instituto_Conserje_idConserje")
    private Conserje conserje;
}