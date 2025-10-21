package com.cmcac.comisiones.repository;
import com.cmcac.comisiones.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AuditorRepository extends JpaRepository<Auditor, Long> {
    
    @Query("SELECT a FROM Auditor a WHERE a.numrun = :numrun AND a.dvrun = :dvrun")
    Optional<Auditor> findByRun(@Param("numrun") Long numrun, @Param("dvrun") String dvrun);
    
    List<Auditor> findByProfesion(Profesion profesion);
}