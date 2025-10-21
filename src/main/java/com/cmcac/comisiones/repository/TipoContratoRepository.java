package com.cmcac.comisiones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cmcac.comisiones.model.TipoContrato;

@Repository
public interface TipoContratoRepository extends JpaRepository<TipoContrato, Long> {
}