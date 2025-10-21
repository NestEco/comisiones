package com.cmcac.comisiones.repository;

import com.cmcac.comisiones.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface AuditoriaRepository extends JpaRepository<Auditoria, AuditoriaId> {
    
    @Query("SELECT a FROM Auditoria a WHERE EXTRACT(MONTH FROM a.finAuditoria) = :mes " +
           "AND EXTRACT(YEAR FROM a.finAuditoria) = :anio")
    List<Auditoria> findByFinAuditoriaMesAnio(
        @Param("mes") Integer mes, 
        @Param("anio") Integer anio
    );
    
    @Query("SELECT a FROM Auditoria a " +
        "WHERE a.auditor.idAuditor = :idAuditor " +
        "AND FUNCTION('MONTH', a.finAuditoria) = :mes " +
        "AND FUNCTION('YEAR', a.finAuditoria) = :anio")
    List<Auditoria> findByAuditorAndMesAnio(@Param("idAuditor") Long idAuditor,
        @Param("mes") int mes,
        @Param("anio") int anio
    );
}
