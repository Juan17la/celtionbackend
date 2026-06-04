package com.disenofinal.celtion.controller;

import com.disenofinal.celtion.dto.request.CitaRequestDTO;
import com.disenofinal.celtion.dto.response.CitaResponseDTO;
import com.disenofinal.celtion.enums.CitaEstadoEnum;
import com.disenofinal.celtion.service.CitaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaService citaService;

    @PostMapping
    public ResponseEntity<CitaResponseDTO> crearCita(@RequestBody CitaRequestDTO dto) {
        return ResponseEntity.ok(citaService.crearCita(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaResponseDTO> obtenerCitaPorId(@PathVariable String id) {
        return ResponseEntity.ok(citaService.obtenerCitaPorId(id));
    }

    @GetMapping("/cliente/{id}")
    public ResponseEntity<List<CitaResponseDTO>> listarPorCliente(@PathVariable String id) {
        return ResponseEntity.ok(citaService.listarCitasPorCliente(id));
    }

    @GetMapping("/profesional/{id}")
    public ResponseEntity<List<CitaResponseDTO>> listarPorProfesional(@PathVariable String id) {
        return ResponseEntity.ok(citaService.listarCitasPorProfesional(id));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<CitaResponseDTO> actualizarEstado(@PathVariable String id, @RequestParam CitaEstadoEnum estado) {
        return ResponseEntity.ok(citaService.actualizarEstadoCita(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelarCita(@PathVariable String id) {
        citaService.cancelarCita(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/disponibilidad")
    public ResponseEntity<Boolean> verificarDisponibilidad(@RequestParam String profesionalId, @RequestParam Date fechaHora, @RequestParam String servicioId) {
        return ResponseEntity.ok(citaService.verificarDisponibilidad(profesionalId, fechaHora, servicioId));
    }
}
