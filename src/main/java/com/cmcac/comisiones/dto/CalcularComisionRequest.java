package com.cmcac.comisiones.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalcularComisionRequest {
    private BigDecimal montoAuditorias;
    private Integer cantidadAuditorias;
    private Long idTipoContrato;
    private Long idProfesion;
    private Long idIsapre;
}