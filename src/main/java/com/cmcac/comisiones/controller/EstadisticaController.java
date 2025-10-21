package com.cmcac.comisiones.controller;

import com.cmcac.comisiones.dto.EstadisticasDTO;
import com.cmcac.comisiones.service.EstadisticaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
public class EstadisticaController {

    private final EstadisticaService estadisticaService;

    /**
     * GET /api/estadisticas
     * Obtiene estadísticas generales para el dashboard
     */
    @GetMapping("/estadisticas")
    public ResponseEntity<EstadisticasDTO> obtenerEstadisticasGenerales() {
        EstadisticasDTO estadisticas = estadisticaService.obtenerEstadisticasGenerales();
        return ResponseEntity.ok(estadisticas);
    }
}