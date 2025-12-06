package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Profesor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profesor {

    @Id
    private Integer idProfesor;

    @Column(length = 45, nullable = false)
    private String nombreP;

    @ManyToOne
    @JoinColumn(name = "Departamento_idDepartamento")
    private Departamento departamento;
}