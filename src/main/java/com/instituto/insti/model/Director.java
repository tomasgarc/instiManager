package com.instituto.insti.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Director")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Director {

    @Id
    private Integer idDirector;

    @Column(nullable = false, length = 45)
    private String nombreD;
}