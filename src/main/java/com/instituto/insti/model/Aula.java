package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Aula")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aula")
    private Integer idAula;

    @Column(name = "num_aula", nullable = false, length = 45)
    private String numAula;

    // Relación con Instituto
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