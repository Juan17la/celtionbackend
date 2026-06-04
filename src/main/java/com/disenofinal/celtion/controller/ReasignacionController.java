package com.disenofinal.celtion.controller;

import com.disenofinal.celtion.dto.request.ReasignacionRequestDTO;
import com.disenofinal.celtion.dto.response.ReasignacionResponseDTO;
import com.disenofinal.celtion.enums.EstadoReasignacionEnum;
import com.disenofinal.celtion.service.ReasignacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reasignaciones")
@RequiredArgsConstructor
public class ReasignacionController {

    private final ReasignacionService reasignacionService;

    @PostMapping
    public ResponseEntity<ReasignacionResponseDTO> crearReasignacion(@RequestBody ReasignacionRequestDTO dto) {
        return ResponseEntity.ok(reasignacionService.crearReasignacion(dto));
    }

    @PatchMapping("/{id}/aprobar")
    public ResponseEntity<ReasignacionResponseDTO> aprobarReasignacion(@PathVariable String id) {
        return ResponseEntity.ok(reasignacionService.aprobarReasignacion(id));
    }

    @PatchMapping("/{id}/rechazar")
    public ResponseEntity<ReasignacionResponseDTO> rechazarReasignacion(@PathVariable String id) {
        return ResponseEntity.ok(reasignacionService.rechazarReasignacion(id));
    }

    @GetMapping("/cita/{citaId}")
    public ResponseEntity<ReasignacionResponseDTO> obtenerPorCita(@PathVariable String citaId) {
        return ResponseEntity.ok(reasignacionService.obtenerReasignacionPorCita(citaId));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ReasignacionResponseDTO>> listarPorEstado(@PathVariable EstadoReasignacionEnum estado) {
        return ResponseEntity.ok(reasignacionService.listarReasignacionesPorEstado(estado));
    }
}
