package com.cmcac.comisiones.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Clase para la clave compuesta
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumenComisionId implements Serializable {
    private Integer mesProceso;
    private Integer annoProceso;
    private String nombreProfesion;
}