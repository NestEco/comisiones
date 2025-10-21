package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


// ============ EMPRESA ============
@Entity
@Table(name = "EMPRESA")
@Data
@NoArgsConstructor
@AllArgsConstructor
class Empresa {
    @Id
    @Column(name = "COD_EMPRESA")
    private Long codEmpresa;
    
    @Column(name = "NOMBRE_EMPRESA", nullable = false, length = 40)
    private String nombreEmpresa;
    
    @ManyToOne
    @JoinColumn(name = "COD_COMUNA")
    private Comuna comuna;
    
    @ManyToOne
    @JoinColumn(name = "COD_SECTOR")
    private Sector sector;
}
