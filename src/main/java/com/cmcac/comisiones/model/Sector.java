package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


// ============ SECTOR ============
@Entity
@Table(name = "SECTOR")
@Data
@NoArgsConstructor
@AllArgsConstructor
class Sector {
    @Id
    @Column(name = "COD_SECTOR")
    private Long codSector;
    
    @Column(name = "NOMBRE_SECTOR", nullable = false, length = 20)
    private String nombreSector;
}
