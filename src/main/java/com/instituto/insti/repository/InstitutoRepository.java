package com.instituto.insti.repository;

import com.instituto.insti.model.Instituto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

@Repository
public interface InstitutoRepository extends JpaRepository<Instituto, Integer> {

    @Query("SELECT i FROM Instituto i WHERE i.idInstituto = :idInstituto")
    List<Instituto> buscarInstitutosPorCiudad(int idInstituto);

    // 1. Búsqueda por nombre
    List<Instituto> findByNombreInstituto(String nombreInstituto);

    // 2. Búsqueda por nombre y dirección
    List<Instituto> findByNombreInstitutoAndDireccion(String nombre, String direccion);

    // 3. Ordenación por nombre ascendente
    List<Instituto> findAllByOrderByNombreInstitutoAsc();

    // 4. Conteo de institutos con cierta dirección
    long countByDireccion(String direccion);
}