package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.math.BigDecimal;

@Entity
@Table(name = "RESUMEN_COMISIONES_AUDITORIAS_MES")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(DetalleComisionId.class)
public class ResumenComision {
    
    @Id
    @Column(name = "MES_PROCESO", nullable = false)
    private Integer mesProceso;
    
    @Id
    @Column(name = "ANNO_PROCESO", nullable = false)
    private Integer annoProceso;
    
    @Id
    @Column(name = "NOMBRE_PROFESION", nullable = false, length = 25)
    private String nombreProfesion;
    
    @Column(name = "TOTAL_AUDITORES", nullable = false)
    private BigDecimal TotalAuditores;
    
    @Column(name = "TOTAL_CON_AUDITORIAS", nullable = false)
    private BigDecimal TotalConAuditorias;

    @Column(name = "TOTAL_SIN_AUDITORIAS", nullable = false)
    private BigDecimal TotalSinAuditorias;

}