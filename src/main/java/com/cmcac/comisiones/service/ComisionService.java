package com.cmcac.comisiones.service;

import com.cmcac.comisiones.model.*;
import com.cmcac.comisiones.repository.*;
import com.cmcac.comisiones.dto.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class ComisionService {

    private final AuditorRepository auditorRepository;
    private final AuditoriaRepository auditoriaRepository;
    private final ProfesionRepository profesionRepository;
    private final DetalleComisionRepository detalleComisionRepository;
    private final ResumenComisionRepository resumenComisionRepository;

    /**
     * REGLA 1: Obtener porcentaje de comisión por monto de auditorías
     */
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

    /**
     * REGLA 2: Obtener porcentaje por volumen de auditorías
     */
    private double obtenerPorcentajePorVolumen(int cantidadAuditorias) {
        if (cantidadAuditorias >= 1 && cantidadAuditorias <= 2) return 0.053;
        if (cantidadAuditorias >= 3 && cantidadAuditorias <= 4) return 0.0728;
        if (cantidadAuditorias >= 5 && cantidadAuditorias <= 10) return 0.0936;
        if (cantidadAuditorias >= 10 && cantidadAuditorias <= 20) return 0.1334;
        
        return 0.0;
    }

    /**
     * REGLA 8: Obtener bono ISAPRE
     */
    private double obtenerBonoIsapre(Isapre isapre) {
        if (isapre == null) return 0.0;
        return isapre.getPorcentajeBono();
    }

    /**
     * Calcular comisión individual de un auditor
     */
    public ComisionCalculadaDTO calcularComisionAuditor(
            Auditor auditor, 
            int mes, 
            int anio, 
            BigDecimal limiteComision) {
        
        // Obtener auditorías finalizadas en el período
        List<Auditoria> auditorias = auditoriaRepository
            .findByAuditorAndMesAnio(auditor.getIdAuditor(), mes, anio);
        
        BigDecimal montoTotal = auditorias.stream()
            .map(a -> {
                Double monto = a.getMontoAuditoria(); // o a.getMontoAuditoria().doubleValue() si es Double
                return monto == null ? BigDecimal.ZERO : BigDecimal.valueOf(monto);
            })
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        int cantidadAuditorias = auditorias.size();
        
        // REGLA 1: Comisión por monto
        double porcMonto = obtenerPorcentajePorMonto(montoTotal);
        BigDecimal comisionMonto = montoTotal.multiply(
            BigDecimal.valueOf(porcMonto)
        ).setScale(2, RoundingMode.HALF_UP);
        
        // REGLA 2: Comisión por volumen
        double porcVolumen = obtenerPorcentajePorVolumen(cantidadAuditorias);
        BigDecimal comisionVolumen = montoTotal.multiply(
            BigDecimal.valueOf(porcVolumen)
        ).setScale(2, RoundingMode.HALF_UP);
        
        // Subtotal base
        BigDecimal subtotal = comisionMonto.add(comisionVolumen);
        
        // REGLA 3: Incentivo por tipo de contrato
        double porcContrato = auditor.getTipoContrato() != null ? 
            auditor.getTipoContrato().getPorcentajeDecimal() : 0.0;
        BigDecimal incentivoContrato = subtotal.multiply(
            BigDecimal.valueOf(porcContrato)
        ).setScale(2, RoundingMode.HALF_UP);
        
        // REGLA 4: Bonificación por profesión (nivel criticidad)
        double porcProfesion = auditor.getProfesion().getPorcentajeBonificacion();
        BigDecimal bonifProfesion = subtotal.multiply(
            BigDecimal.valueOf(porcProfesion)
        ).setScale(2, RoundingMode.HALF_UP);
        
        // REGLA 8: Bono ISAPRE
        double porcIsapre = obtenerBonoIsapre(auditor.getIsapre());
        BigDecimal bonoIsapre = subtotal.multiply(
            BigDecimal.valueOf(porcIsapre)
        ).setScale(2, RoundingMode.HALF_UP);
        
        // Total comisión
        BigDecimal comisionTotal = subtotal
            .add(incentivoContrato)
            .add(bonifProfesion)
            .add(bonoIsapre)
            .setScale(2, RoundingMode.HALF_UP);
        
        // REGLA 5: Aplicar límite
        boolean limiteAplicado = false;
        if (comisionTotal.compareTo(limiteComision) > 0) {
            comisionTotal = limiteComision;
            limiteAplicado = true;
        }
        
        return ComisionCalculadaDTO.builder()
            .runAuditor(auditor.getRunFormateado())
            .nombreAuditor(auditor.getNombreCompleto())
            .nombreProfesion(auditor.getProfesion().getNombreProfesion())
            .cantidadAuditorias(cantidadAuditorias)
            .montoTotalAuditorias(montoTotal)
            .comisionMonto(comisionMonto)
            .comisionVolumen(comisionVolumen)
            .incentivoContrato(incentivoContrato)
            .bonificacionProfesion(bonifProfesion)
            .bonoIsapre(bonoIsapre)
            .comisionTotal(comisionTotal)
            .limiteAplicado(limiteAplicado)
            .porcMonto(porcMonto)
            .porcVolumen(porcVolumen)
            .porcContrato(porcContrato)
            .porcProfesion(porcProfesion)
            .porcIsapre(porcIsapre)
            .build();
    }

    /**
     * PROCESO PRINCIPAL: Procesar todas las comisiones del mes
     */
    @Transactional
    public ResultadoProcesoDTO procesarComisionesMes(
            int mes, 
            int anio, 
            BigDecimal limiteComision,
            boolean truncarTablas) {
        
        log.info("Iniciando procesamiento de comisiones - Mes: {}, Año: {}", mes, anio);
        
        // Truncar tablas si se solicita
        if (truncarTablas) {
            detalleComisionRepository.deleteAll();
            resumenComisionRepository.deleteAll();
            log.info("Tablas truncadas correctamente");
        }
        
        List<Profesion> profesiones = profesionRepository.findAll();
        List<DetalleComision> detalles = new ArrayList<>();
        Map<String, ResumenProfesionDTO> resumenesPorProfesion = new HashMap<>();
        
        int totalAuditoresEvaluados = 0;
        int totalConComision = 0;
        int totalSinAuditorias = 0;
        int totalLimitesExcedidos = 0;
        BigDecimal sumaComisiones = BigDecimal.ZERO;
        
        // Procesar por cada profesión (Cursor sin parámetros)
        for (Profesion profesion : profesiones) {
            log.debug("Procesando profesión: {}", profesion.getNombreProfesion());
            
            List<Auditor> auditores = auditorRepository.findByProfesion(profesion);
            
            int auditoresConAuditorias = 0;
            int auditoresSinAuditorias = 0;
            BigDecimal montoTotalProfesion = BigDecimal.ZERO;
            BigDecimal comisionesTotalProfesion = BigDecimal.ZERO;
            
            // Procesar cada auditor (Cursor con parámetros)
            for (Auditor auditor : auditores) {
                totalAuditoresEvaluados++;
                
                ComisionCalculadaDTO comision = calcularComisionAuditor(
                    auditor, mes, anio, limiteComision
                );
                
                if (comision.getCantidadAuditorias() > 0) {
                    auditoresConAuditorias++;
                    totalConComision++;
                    
                    // Guardar detalle
                    DetalleComision detalle = DetalleComision.builder()
                        .mesProceso(mes)
                        .annoProceso(anio)
                        .runAuditor(comision.getRunAuditor())
                        .nombreAuditor(comision.getNombreAuditor())
                        .nombreProfesion(comision.getNombreProfesion())
                        .comisionMontoAudit(comision.getComisionMonto())
                        .comisionTotalAudit(comision.getComisionVolumen())
                        .comisionProfCritica(comision.getBonificacionProfesion())
                        .comisionExtra(comision.getIncentivoContrato().add(comision.getBonoIsapre()))
                        .totalComisionAudit(comision.getComisionTotal())
                        .totalComisionEmpresa(BigDecimal.ZERO)
                        .build();
                    
                    detalles.add(detalle);
                    
                    montoTotalProfesion = montoTotalProfesion.add(
                        comision.getMontoTotalAuditorias()
                    );
                    comisionesTotalProfesion = comisionesTotalProfesion.add(
                        comision.getComisionTotal()
                    );
                    sumaComisiones = sumaComisiones.add(comision.getComisionTotal());
                    
                    if (comision.isLimiteAplicado()) {
                        totalLimitesExcedidos++;
                    }
                } else {
                    auditoresSinAuditorias++;
                    totalSinAuditorias++;
                }
            }
            
            // Crear resumen por profesión
            resumenesPorProfesion.put(
                profesion.getNombreProfesion(),
                ResumenProfesionDTO.builder()
                    .nombreProfesion(profesion.getNombreProfesion())
                    .totalAuditores(auditores.size())
                    .totalConAuditorias(auditoresConAuditorias)
                    .totalSinAuditorias(auditoresSinAuditorias)
                    .montoTotalAuditorias(montoTotalProfesion)
                    .totalComisiones(comisionesTotalProfesion)
                    .build()
            );
        }
        
        // Guardar en base de datos
        detalleComisionRepository.saveAll(detalles);
        
        
        BigDecimal promedioComision = totalConComision > 0 ?
            sumaComisiones.divide(BigDecimal.valueOf(totalConComision), 2, RoundingMode.HALF_UP) :
            BigDecimal.ZERO;
        
        log.info("Procesamiento completado - Total comisiones: ${}", sumaComisiones);
        
        return ResultadoProcesoDTO.builder()
            .profesiones_procesadas(profesiones.size())
            .auditores_evaluados(totalAuditoresEvaluados)
            .auditores_con_comision(totalConComision)
            .auditores_sin_auditorias(totalSinAuditorias)
            .auditorias_finalizadas(detalles.stream()
                .mapToInt(d -> 1)
                .sum())
            .total_comisiones(sumaComisiones.doubleValue())
            .promedio_comision(promedioComision.doubleValue())
            .limites_excedidos(totalLimitesExcedidos)
            .build();
    }


}