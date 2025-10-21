package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

// ============ ESTADO CIVIL ============
@Entity
@Table(name = "ESTADO_CIVIL")
@Data
@NoArgsConstructor
@AllArgsConstructor
class EstadoCivil {
    @Id
    @Column(name = "COD_ESTCIVIL")
    private Long codEstcivil;
    
    @Column(name = "DESC_ESTCIVIL", nullable = false, length = 25)
    private String descEstcivil;
}
