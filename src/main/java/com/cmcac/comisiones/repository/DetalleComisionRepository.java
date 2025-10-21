package com.cmcac.comisiones.repository;

import com.cmcac.comisiones.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DetalleComisionRepository extends JpaRepository<DetalleComision, DetalleComisionId> {
    
    List<DetalleComision> findByMesProcesoAndAnnoProceso(Integer mes, Integer anio);
    
    List<DetalleComision> findByRunAuditorAndMesProcesoAndAnnoProceso(
        String runAuditor, Integer mes, Integer anio
    );
}