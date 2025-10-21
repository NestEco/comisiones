package com.cmcac.comisiones.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

// DTO para resultado del proceso
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResultadoProcesoDTO {
    private Integer profesiones_procesadas;
    private Integer auditores_evaluados;
    private Integer auditores_con_comision;
    private Integer auditores_sin_auditorias;
    private Integer auditorias_finalizadas;
    private Double total_comisiones;
    private Double promedio_comision;
    private Integer limites_excedidos;
}