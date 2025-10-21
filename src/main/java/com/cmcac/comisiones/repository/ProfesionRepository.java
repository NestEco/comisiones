package com.cmcac.comisiones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cmcac.comisiones.model.Profesion;

@Repository
public interface ProfesionRepository extends JpaRepository<Profesion, Long> {
}