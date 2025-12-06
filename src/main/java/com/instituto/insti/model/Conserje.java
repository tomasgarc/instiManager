package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Conserje")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Conserje {

    @Id
    private Integer idConserje;

    @Column(nullable = false, length = 45)
    private String nombreC;
}