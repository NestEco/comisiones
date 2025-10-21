package com.cmcac.comisiones.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Clase para la clave compuesta
@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class DetalleComisionId implements Serializable {
    private Integer mesProceso;
    private Integer annoProceso;
    private String runAuditor;

    // equals() y hashCode() son necesarios para claves compuestas
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DetalleComisionId that = (DetalleComisionId) o;
        return Objects.equals(mesProceso, that.mesProceso) && 
               Objects.equals(annoProceso, that.annoProceso) && 
               Objects.equals(runAuditor, that.runAuditor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(mesProceso, annoProceso, runAuditor);
    }
}