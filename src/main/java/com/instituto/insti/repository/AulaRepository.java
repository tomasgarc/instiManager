package com.instituto.insti.repository;


import com.instituto.insti.model.Aula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

@Repository
public interface AulaRepository extends JpaRepository<Aula, Integer> {

    @Query("SELECT a FROM Aula a WHERE a.instituto.idInstituto = :idInstituto")
    List<Aula> buscarAulasPorInstituto(Integer idInstituto);

    // 1. Borrar aulas por número
    @Modifying
    @Query("DELETE FROM Aula a WHERE a.numAula = :numAula")
    void deleteByNumAula(String numAula);

    // 2. Borrar aulas de un instituto específico
    @Modifying
    @Query("DELETE FROM Aula a WHERE a.instituto.idInstituto = :idInstituto")
    void deleteByInstitutoId(Integer idInstituto);

    // 3. Búsqueda de aulas por número de aula y nombre de instituto
    List<Aula> findByNumAulaAndInstitutoNombreInstituto(String numAula, String nombreInstituto);
}