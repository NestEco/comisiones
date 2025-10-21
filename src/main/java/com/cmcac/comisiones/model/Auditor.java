package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;


@Entity
@Table(name = "AUDITOR")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Auditor {
    
    @Id
    @Column(name = "ID_AUDITOR")
    private Long idAuditor;
    
    @Column(name = "NUMRUN", nullable = false)
    private Long numrun;
    
    @Column(name = "DVRUN", nullable = false, length = 1)
    private String dvrun;
    
    @ManyToOne
    @JoinColumn(name = "COD_COMUNA")
    private Comuna comuna;
    
    @ManyToOne
    @JoinColumn(name = "COD_PROFESION", nullable = false)
    private Profesion profesion;
    
    @Column(name = "APPATERNO", nullable = false, length = 15)
    private String appaterno;
    
    @Column(name = "APMATERNO", nullable = false, length = 15)
    private String apmaterno;
    
    @Column(name = "NOMBRE", nullable = false, length = 20)
    private String nombre;
    
    @ManyToOne
    @JoinColumn(name = "COD_ESTCIVIL", nullable = false)
    private EstadoCivil estadoCivil;
    
    @Column(name = "PUNTAJE")
    private Integer puntaje;
    
    @Column(name = "SUELDO", nullable = false)
    private BigDecimal sueldo;
    
    @ManyToOne
    @JoinColumn(name = "COD_AFP", nullable = false)
    private Afp afp;
    
    @ManyToOne
    @JoinColumn(name = "COD_ISAPRE", nullable = false)
    private Isapre isapre;
    
    @ManyToOne
    @JoinColumn(name = "COD_TPCONTRATO")
    private TipoContrato tipoContrato;
    
    @Column(name = "NUMRUN_SUP")
    private Long numrunSup;
    
    @Transient
    public String getNombreCompleto() {
        return nombre + " " + appaterno + " " + apmaterno;
    }
    
    @Transient
    public String getRunFormateado() {
        return numrun + "-" + dvrun;
    }
}













