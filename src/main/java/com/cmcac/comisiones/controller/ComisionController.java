package com.cmcac.comisiones.controller;

import com.cmcac.comisiones.dto.*;
import com.cmcac.comisiones.service.ComisionService;
import com.cmcac.comisiones.service.ConsultaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/comisiones")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
public class ComisionController {

    private final ComisionService comisionService;
    private final ConsultaService consultaService;

    /**
     * POST /api/comisiones/procesar
     * Procesa todas las comisiones del mes
     */
    @PostMapping("/procesar")
    public ResponseEntity<ApiResponse<ResultadoProcesoDTO>> procesarComisiones(
            @RequestBody ProcesarComisionRequest request) {
        
        try {
            log.info("Procesando comisiones - Mes: {}, Año: {}", 
                request.getMes(), request.getAnio());
            
            ResultadoProcesoDTO resultado = comisionService.procesarComisionesMes(
                request.getMes(),
                request.getAnio(),
                BigDecimal.valueOf(request.getLimiteComision()),
                request.getTruncarTablas()
            );
            
            return ResponseEntity.ok(
                ApiResponse.<ResultadoProcesoDTO>builder()
                    .success(true)
                    .mensaje("Procesamiento completado exitosamente")
                    .data(resultado)
                    .build()
            );
            
        } catch (Exception e) {
            log.error("Error procesando comisiones", e);
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.<ResultadoProcesoDTO>builder()
                    .success(false)
                    .mensaje("Error en el procesamiento")
                    .error(e.getMessage())
                    .build()
                );
        }
    }

    /**
     * GET /api/comisiones/consultar
     * Consulta comisiones de un auditor
     */
    @GetMapping("/consultar")
    public ResponseEntity<List<ComisionCalculadaDTO>> consultarComisiones(
            @RequestParam String runAuditor,
            @RequestParam(required = false) Integer mes,
            @RequestParam(required = false) Integer anio) {
        
        try {
            List<ComisionCalculadaDTO> comisiones = 
                consultaService.consultarComisionesAuditor(runAuditor, mes, anio);
            
            return ResponseEntity.ok(comisiones);
            
        } catch (Exception e) {
            log.error("Error consultando comisiones", e);
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(null);
        }
    }

    /**
     * POST /api/comisiones/calcular
     * Calcula comisión simulada
     */
    @PostMapping("/calcular")
    public ResponseEntity<ComisionCalculadaDTO> calcularComision(
            @RequestBody CalcularComisionRequest request) {
        
        try {
            ComisionCalculadaDTO comision = 
                consultaService.calcularComisionSimulada(request);
            
            return ResponseEntity.ok(comision);
            
        } catch (Exception e) {
            log.error("Error calculando comisión", e);
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(null);
        }
    }
}