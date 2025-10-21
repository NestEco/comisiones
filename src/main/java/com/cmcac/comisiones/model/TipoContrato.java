package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

// ============ TIPO CONTRATO ============
@Entity
@Table(name = "TIPO_CONTRATO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoContrato {
    @Id
    @Column(name = "COD_TPCONTRATO")
    private Long codTpcontrato;
    
    @Column(name = "NOMBRE_TPCONTRATO", nullable = false, length = 30)
    private String nombreTpcontrato;
    
    @Column(name = "PORC_INCENTIVO", nullable = false)
    private Integer porcIncentivo;
    
    @Transient
    public Double getPorcentajeDecimal() {
        return porcIncentivo / 100.0;
    }
}