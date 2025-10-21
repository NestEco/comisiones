package com.cmcac.comisiones.repository;

import com.cmcac.comisiones.model.ResumenComision;
import com.cmcac.comisiones.model.ResumenComisionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumenComisionRepository extends JpaRepository<ResumenComision, ResumenComisionId> {
    
    // Ejemplo de método personalizado: buscar por año y mes
    ResumenComision findByMesProcesoAndAnnoProceso(Integer mesProceso, Integer annoProceso);

    // Ejemplo: obtener todas las comisiones de una profesión específica
    java.util.List<ResumenComision> findByNombreProfesion(String nombreProfesion);
}
