package com.instituto.insti.repository;

import com.instituto.insti.model.Conserje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConserjeRepository extends JpaRepository<Conserje, Integer> {
}