package com.cmcac.comisiones.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class AuditoriaId implements Serializable {
    private Long idAuditor;
    private Integer codEmpresa;
    private Date inicioAuditoria;

    public AuditoriaId() {}

    public AuditoriaId(Long idAuditor, Integer codEmpresa, Date inicioAuditoria) {
        this.idAuditor = idAuditor;
        this.codEmpresa = codEmpresa;
        this.inicioAuditoria = inicioAuditoria;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AuditoriaId)) return false;
        AuditoriaId that = (AuditoriaId) o;
        return Objects.equals(idAuditor, that.idAuditor) &&
               Objects.equals(codEmpresa, that.codEmpresa) &&
               Objects.equals(inicioAuditoria, that.inicioAuditoria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAuditor, codEmpresa, inicioAuditoria);
    }
}

