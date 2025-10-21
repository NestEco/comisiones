package com.cmcac.comisiones.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EstadisticasDTO {
    private Integer auditoresActivos;
    private Integer auditoriasFinalizadas;
    private Double comisionesMes;
    private Integer totalErrores;
}