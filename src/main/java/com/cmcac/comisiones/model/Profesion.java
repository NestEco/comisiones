package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "PROFESION")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profesion {
    @Id
    @Column(name = "COD_PROFESION")
    private Long codIsapre;
    
    @Column(name = "NOMBRE_PROFESION", nullable = false, length = 20)
    private String nombreProfesion;

    public double getPorcentajeBonificacion() {
    // Asumimos que codIsapre indica el nivel de la profesión (1, 2, 3, 4)
    if (codIsapre == null) return 0.0;

    switch (codIsapre.intValue()) {
        case 1:
            return 0.01; // 1%
        case 2:
            return 0.03; // 3%
        case 3:
            return 0.04; // 4%
        case 4:
            return 0.06; // 6%
        default:
            return 0.0;  // Sin bonificación para niveles desconocidos
    }
}
    

}