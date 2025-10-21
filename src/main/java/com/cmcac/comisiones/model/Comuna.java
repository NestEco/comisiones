package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

// ============ COMUNA ============
@Entity
@Table(name = "COMUNA")
@Data
@NoArgsConstructor
@AllArgsConstructor
class Comuna {
    @Id
    @Column(name = "COD_COMUNA")
    private Long codComuna;
    
    @Column(name = "NOM_COMUNA", nullable = false, length = 20)
    private String nomComuna;
    
    @Column(name = "CODEMP_COMUNA", nullable = false)
    private Integer codempComuna;
}