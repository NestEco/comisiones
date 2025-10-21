package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.math.BigDecimal;

@Entity
@Table(name = "DETALLE_COMISIONES_AUDITORIAS_MES")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(DetalleComisionId.class)
public class DetalleComision {
    
    @Id
    @Column(name = "MES_PROCESO", nullable = false)
    private Integer mesProceso;
    
    @Id
    @Column(name = "ANNO_PROCESO", nullable = false)
    private Integer annoProceso;
    
    @Id
    @Column(name = "RUN_AUDITOR", nullable = false, length = 15)
    private String runAuditor;
    
    @Column(name = "NOMBRE_AUDITOR", nullable = false, length = 50)
    private String nombreAuditor;
    
    @Column(name = "NOMBRE_PROFESION", nullable = false, length = 25)
    private String nombreProfesion;
    
    @Column(name = "COMISION_TOTAL_AUDIT", nullable = false)
    private BigDecimal comisionTotalAudit;
    
    @Column(name = "COMISION_MONTO_AUDIT", nullable = false)
    private BigDecimal comisionMontoAudit;
    
    @Column(name = "COMISION_PROF_CRITICA", nullable = false)
    private BigDecimal comisionProfCritica;
    
    @Column(name = "COMISION_EXTRA", nullable = false)
    private BigDecimal comisionExtra;
    
    @Column(name = "TOTAL_COMISION_AUDIT", nullable = false)
    private BigDecimal totalComisionAudit;
    
    @Column(name = "TOTAL_COMISION_EMPRESA", nullable = false)
    private BigDecimal totalComisionEmpresa;
}