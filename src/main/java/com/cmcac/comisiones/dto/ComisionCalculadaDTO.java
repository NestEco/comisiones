package com.cmcac.comisiones.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

// DTO para resultado del cálculo de comisión
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComisionCalculadaDTO {
    private String runAuditor;
    private String nombreAuditor;
    private String nombreProfesion;
    private Integer cantidadAuditorias;
    private BigDecimal montoTotalAuditorias;
    private BigDecimal comisionMonto;
    private BigDecimal comisionVolumen;
    private BigDecimal incentivoContrato;
    private BigDecimal bonificacionProfesion;
    private BigDecimal bonoIsapre;
    private BigDecimal comisionTotal;
    private boolean limiteAplicado;
    
    // Porcentajes aplicados
    private Double porcMonto;
    private Double porcVolumen;
    private Double porcContrato;
    private Double porcProfesion;
    private Double porcIsapre;
}