package com.cmcac.comisiones.service;

import com.cmcac.comisiones.dto.*;
import com.cmcac.comisiones.model.*;
import com.cmcac.comisiones.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ConsultaService {

    private final DetalleComisionRepository detalleComisionRepository;
    private final TipoContratoRepository tipoContratoRepository;
    private final ProfesionRepository profesionRepository;
    private final IsapreRepository isapreRepository;

    /**
     * Consultar comisiones de un auditor específico
     */
    public List<ComisionCalculadaDTO> consultarComisionesAuditor(
            String runAuditor, 
            Integer mes, 
            Integer anio) {
        
        // Buscar en tabla de detalles procesados
        if (mes != null && anio != null) {
            List<DetalleComision> detalles = 
                detalleComisionRepository.findByRunAuditorAndMesProcesoAndAnnoProceso(
                    runAuditor, mes, anio
                );
            
            return detalles.stream()
                .map(this::convertirDetalleADTO)
                .collect(Collectors.toList());
        }
        
        // Si no hay filtros, buscar todos los períodos
        return detalleComisionRepository.findAll().stream()
            .filter(d -> d.getRunAuditor().equals(runAuditor))
            .map(this::convertirDetalleADTO)
            .collect(Collectors.toList());
    }

    /**
     * Calcular comisión simulada (sin guardar en BD)
     */
    public ComisionCalculadaDTO calcularComisionSimulada(CalcularComisionRequest request) {
        
        BigDecimal montoTotal = request.getMontoAuditorias();
        int cantidad = request.getCantidadAuditorias();
        
        // Obtener porcentajes
        double porcMonto = obtenerPorcentajePorMonto(montoTotal);
        double porcVolumen = obtenerPorcentajePorVolumen(cantidad);
        
        // Calcular comisiones base
        BigDecimal comisionMonto = montoTotal
            .multiply(BigDecimal.valueOf(porcMonto))
            .setScale(2, RoundingMode.HALF_UP);
        
        BigDecimal comisionVolumen = montoTotal
            .multiply(BigDecimal.valueOf(porcVolumen))
            .setScale(2, RoundingMode.HALF_UP);
        
        BigDecimal subtotal = comisionMonto.add(comisionVolumen);
        
        // Obtener porcentajes adicionales
        double porcContrato = 0.0;
        if (request.getIdTipoContrato() != null) {
            TipoContrato tipoContrato = tipoContratoRepository
                .findById(request.getIdTipoContrato())
                .orElse(null);
            if (tipoContrato != null) {
                porcContrato = tipoContrato.getPorcentajeDecimal();
            }
        }
        
        double porcProfesion = 0.0;
        String nombreProfesion = "";
        if (request.getIdProfesion() != null) {
            Profesion profesion = profesionRepository
                .findById(request.getIdProfesion())
                .orElse(null);
            if (profesion != null) {
                porcProfesion = profesion.getPorcentajeBonificacion();
                nombreProfesion = profesion.getNombreProfesion();
            }
        }
        
        double porcIsapre = 0.0;
        if (request.getIdIsapre() != null) {
            Isapre isapre = isapreRepository
                .findById(request.getIdIsapre())
                .orElse(null);
            if (isapre != null) {
                porcIsapre = isapre.getPorcentajeBono();
            }
        }
        
        // Calcular bonificaciones
        BigDecimal incentivoContrato = subtotal
            .multiply(BigDecimal.valueOf(porcContrato))
            .setScale(2, RoundingMode.HALF_UP);
        
        BigDecimal bonifProfesion = subtotal
            .multiply(BigDecimal.valueOf(porcProfesion))
            .setScale(2, RoundingMode.HALF_UP);
        
        BigDecimal bonoIsapre = subtotal
            .multiply(BigDecimal.valueOf(porcIsapre))
            .setScale(2, RoundingMode.HALF_UP);
        
        BigDecimal comisionTotal = subtotal
            .add(incentivoContrato)
            .add(bonifProfesion)
            .add(bonoIsapre)
            .setScale(2, RoundingMode.HALF_UP);
        
        return ComisionCalculadaDTO.builder()
            .nombreProfesion(nombreProfesion)
            .cantidadAuditorias(cantidad)
            .montoTotalAuditorias(montoTotal)
            .comisionMonto(comisionMonto)
            .comisionVolumen(comisionVolumen)
            .incentivoContrato(incentivoContrato)
            .bonificacionProfesion(bonifProfesion)
            .bonoIsapre(bonoIsapre)
            .comisionTotal(comisionTotal)
            .porcMonto(porcMonto * 100)
            .porcVolumen(porcVolumen * 100)
            .porcContrato(porcContrato * 100)
            .porcProfesion(porcProfesion * 100)
            .porcIsapre(porcIsapre * 100)
            .limiteAplicado(false)
            .build();
    }

    private ComisionCalculadaDTO convertirDetalleADTO(DetalleComision detalle) {
        return ComisionCalculadaDTO.builder()
            .runAuditor(detalle.getRunAuditor())
            .nombreAuditor(detalle.getNombreAuditor())
            .nombreProfesion(detalle.getNombreProfesion())
            .comisionMonto(detalle.getComisionMontoAudit())
            .comisionVolumen(detalle.getComisionTotalAudit())
            .bonificacionProfesion(detalle.getComisionProfCritica())
            .incentivoContrato(detalle.getComisionExtra())
            .comisionTotal(detalle.getTotalComisionAudit())
            .build();
    }

    private double obtenerPorcentajePorMonto(BigDecimal montoTotal) {
        double monto = montoTotal.doubleValue();
        
        if (monto >= 100000 && monto <= 400000) return 0.07;
        if (monto >= 500000 && monto <= 600000) return 0.09;
        if (monto >= 600001 && monto <= 800000) return 0.11;
        if (monto >= 800001 && monto <= 1200000) return 0.13;
        if (monto >= 1200001 && monto <= 1300000) return 0.15;
        if (monto >= 1200000 && monto <= 1400000) return 0.19;
        if (monto >= 1400001 && monto <= 1800000) return 0.21;
        if (monto >= 1800001 && monto <= 3000000) return 0.25;
        
        return 0.0;
    }

    private double obtenerPorcentajePorVolumen(int cantidadAuditorias) {
        if (cantidadAuditorias >= 1 && cantidadAuditorias <= 2) return 0.053;
        if (cantidadAuditorias >= 3 && cantidadAuditorias <= 4) return 0.0728;
        if (cantidadAuditorias >= 5 && cantidadAuditorias <= 10) return 0.0936;
        if (cantidadAuditorias >= 10 && cantidadAuditorias <= 20) return 0.1334;
        
        return 0.0;
    }
}