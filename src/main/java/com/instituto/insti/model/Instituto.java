package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Instituto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Instituto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_instituto")
    private Integer idInstituto;

    @Column(name = "nombre_instituto", length = 45, nullable = false)
    private String nombreInstituto;

    @Column(name = "direccion", length = 45, nullable = false)
    private String direccion;

    @ManyToOne
    @JoinColumn(name = "Director_idDirector")
    private Director director;

    @ManyToOne
    @JoinColumn(name = "Conserje_idConserje")
    private Conserje conserje;
}