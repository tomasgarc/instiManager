package com.instituto.insti.repository;

import com.instituto.insti.model.Alumno_has_Aula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Alumno_has_AulaRepository extends JpaRepository<Alumno_has_Aula, Long> {
}