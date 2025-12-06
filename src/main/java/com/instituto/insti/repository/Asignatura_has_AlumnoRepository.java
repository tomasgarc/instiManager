package com.instituto.insti.repository;

import com.instituto.insti.model.Asignatura_has_Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Asignatura_has_AlumnoRepository extends JpaRepository<Asignatura_has_Alumno, Long> {
}