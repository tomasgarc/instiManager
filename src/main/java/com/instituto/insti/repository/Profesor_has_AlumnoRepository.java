package com.instituto.insti.repository;

import com.instituto.insti.model.Profesor_has_Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Profesor_has_AlumnoRepository extends JpaRepository<Profesor_has_Alumno, Long> {
}