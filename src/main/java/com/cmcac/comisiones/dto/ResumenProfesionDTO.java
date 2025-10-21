package com.cmcac.comisiones.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResumenProfesionDTO {
    private String nombreProfesion;
    private Integer totalAuditores;
    private Integer totalConAuditorias;
    private Integer totalSinAuditorias;
    private BigDecimal montoTotalAuditorias;
    private BigDecimal totalComisiones;
}