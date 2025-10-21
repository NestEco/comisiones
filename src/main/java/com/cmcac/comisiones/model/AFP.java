package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

// ============ AFP ============
@Entity
@Table(name = "AFP")
@Data
@NoArgsConstructor
@AllArgsConstructor
class Afp {
    @Id
    @Column(name = "COD_AFP")
    private Long codAfp;
    
    @Column(name = "NOMBRE_AFP", nullable = false, length = 20)
    private String nombreAfp;
    
    @Column(name = "PORC", nullable = false)
    private BigDecimal porc;
}