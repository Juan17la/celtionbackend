package com.disenofinal.celtion.controller;

import com.disenofinal.celtion.dto.request.CalificacionRequestDTO;
import com.disenofinal.celtion.dto.response.CalificacionResponseDTO;
import com.disenofinal.celtion.enums.EstadoCalificacionEnum;
import com.disenofinal.celtion.service.CalificacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calificaciones")
@RequiredArgsConstructor
public class CalificacionController {

    private final CalificacionService calificacionService;

    @PostMapping
    public ResponseEntity<CalificacionResponseDTO> crearCalificacion(@RequestBody CalificacionRequestDTO dto) {
        return ResponseEntity.ok(calificacionService.crearCalificacion(dto));
    }

    @PatchMapping("/{id}/respuesta")
    public ResponseEntity<CalificacionResponseDTO> responderCalificacion(@PathVariable String id, @RequestParam String respuesta) {
        return ResponseEntity.ok(calificacionService.responderCalificacion(id, respuesta));
    }

    @GetMapping("/cita/{citaId}")
    public ResponseEntity<CalificacionResponseDTO> obtenerPorCita(@PathVariable String citaId) {
        return ResponseEntity.ok(calificacionService.obtenerCalificacionPorCita(citaId));
    }

    @GetMapping("/profesional/{id}")
    public ResponseEntity<List<CalificacionResponseDTO>> listarPorProfesional(@PathVariable String id) {
        return ResponseEntity.ok(calificacionService.listarCalificacionesPorProfesional(id));
    }

    @GetMapping("/servicio/{id}")
    public ResponseEntity<List<CalificacionResponseDTO>> listarPorServicio(@PathVariable String id) {
        return ResponseEntity.ok(calificacionService.listarCalificacionesPorServicio(id));
    }

    @GetMapping("/profesional/{id}/promedio")
    public ResponseEntity<Double> promedioEstrellas(@PathVariable String id) {
        return ResponseEntity.ok(calificacionService.calcularPromedioEstrellas(id));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<CalificacionResponseDTO> cambiarEstado(@PathVariable String id, @RequestParam EstadoCalificacionEnum estado) {
        return ResponseEntity.ok(calificacionService.cambiarEstadoCalificacion(id, estado));
    }
}
