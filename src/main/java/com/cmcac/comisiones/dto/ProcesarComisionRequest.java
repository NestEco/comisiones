package com.cmcac.comisiones.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcesarComisionRequest {
    private Integer mes;
    private Integer anio;
    private Integer limiteComision;
    private Boolean truncarTablas = true;
}