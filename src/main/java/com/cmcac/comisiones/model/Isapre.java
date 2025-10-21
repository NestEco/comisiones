package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

// ============ ISAPRE ============
@Entity
@Table(name = "ISAPRE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public
class Isapre {
    @Id
    @Column(name = "COD_ISAPRE")
    private Long codIsapre;
    
    @Column(name = "NOMBRE_ISAPRE", nullable = false, length = 20)
    private String nombreIsapre;
    
    /**
     * Calcula el bono ISAPRE según el nombre
     */
    @Transient
    public Double getPorcentajeBono() {
        String nombre = nombreIsapre.toUpperCase();
        if (nombre.contains("COLMENA")) return 0.05;
        if (nombre.contains("CRUZ")) return 0.04;
        if (nombre.contains("CONSALUD")) return 0.03;
        if (nombre.contains("BANMEDICA")) return 0.04;
        if (nombre.contains("VIDA")) return 0.02;
        return 0.0;
    }
}