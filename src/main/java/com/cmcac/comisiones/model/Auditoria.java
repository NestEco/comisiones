package com.cmcac.comisiones.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "AUDITORIA", schema = "ENCARGO_1")
@IdClass(AuditoriaId.class)
public class Auditoria implements Serializable {

    @Id
    @Column(name = "ID_AUDITOR", nullable = false)
    private Long idAuditor;

    @Id
    @Column(name = "COD_EMPRESA", nullable = false)
    private Integer codEmpresa;

    @Id
    @Temporal(TemporalType.DATE)
    @Column(name = "INICIO_AUDITORIA", nullable = false)
    private Date inicioAuditoria;

    @Column(name = "MONTO_AUDITORIA", nullable = false)
    private Double montoAuditoria;

    @Temporal(TemporalType.DATE)
    @Column(name = "FIN_AUDITORIA")
    private Date finAuditoria;

    // --- Relaciones ---
    @ManyToOne
    @JoinColumn(name = "ID_AUDITOR", insertable = false, updatable = false)
    private Auditor auditor;

    @ManyToOne
    @JoinColumn(name = "COD_EMPRESA", insertable = false, updatable = false)
    private Empresa empresa;

    // --- Constructores ---
    public Auditoria() {}

    public Auditoria(Long idAuditor, Integer codEmpresa, Date inicioAuditoria, Double montoAuditoria, Date finAuditoria) {
        this.idAuditor = idAuditor;
        this.codEmpresa = codEmpresa;
        this.inicioAuditoria = inicioAuditoria;
        this.montoAuditoria = montoAuditoria;
        this.finAuditoria = finAuditoria;
    }

    // --- Getters y Setters ---
    public Long getIdAuditor() {
        return idAuditor;
    }

    public void setIdAuditor(Long idAuditor) {
        this.idAuditor = idAuditor;
    }

    public Integer getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(Integer codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public Date getInicioAuditoria() {
        return inicioAuditoria;
    }

    public void setInicioAuditoria(Date inicioAuditoria) {
        this.inicioAuditoria = inicioAuditoria;
    }

    public Double getMontoAuditoria() {
        return montoAuditoria;
    }

    public void setMontoAuditoria(Double montoAuditoria) {
        this.montoAuditoria = montoAuditoria;
    }

    public Date getFinAuditoria() {
        return finAuditoria;
    }

    public void setFinAuditoria(Date finAuditoria) {
        this.finAuditoria = finAuditoria;
    }

    public Auditor getAuditor() {
        return auditor;
    }

    public void setAuditor(Auditor auditor) {
        this.auditor = auditor;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
}