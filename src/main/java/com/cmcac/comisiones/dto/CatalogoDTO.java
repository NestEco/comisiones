package com.cmcac.comisiones.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CatalogoDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double porcentaje;
}