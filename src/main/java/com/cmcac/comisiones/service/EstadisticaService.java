package com.cmcac.comisiones.service;

import com.cmcac.comisiones.dto.EstadisticasDTO;
import com.cmcac.comisiones.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EstadisticaService {

    private final AuditorRepository auditorRepository;
    private final AuditoriaRepository auditoriaRepository;
    private final DetalleComisionRepository detalleComisionRepository;

    /**
     * Obtiene estadísticas generales para el dashboard
     */
    public EstadisticasDTO obtenerEstadisticasGenerales() {
        // Obtener mes y año actual
        LocalDate ahora = LocalDate.now();
        int mesActual = ahora.getMonthValue();
        int anioActual = ahora.getYear();
        
        // Total de auditores activos
        long totalAuditores = auditorRepository.count();
        
        // Auditorías finalizadas en el mes actual
        long auditoriasFinalizadas = auditoriaRepository
            .findByFinAuditoriaMesAnio(mesActual, anioActual)
            .size();
        
        // Comisiones del mes actual
        BigDecimal comisionesMes = detalleComisionRepository
            .findByMesProcesoAndAnnoProceso(mesActual, anioActual)
            .stream()
            .map(d -> d.getTotalComisionAudit())
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        
        return EstadisticasDTO.builder()
            .auditoresActivos((int) totalAuditores)
            .auditoriasFinalizadas((int) auditoriasFinalizadas)
            .comisionesMes(comisionesMes.doubleValue())
            .build();
    }
}