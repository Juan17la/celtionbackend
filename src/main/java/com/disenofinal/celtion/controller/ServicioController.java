package com.disenofinal.celtion.controller;

import com.disenofinal.celtion.dto.request.DisponibilidadServicioRequestDTO;
import com.disenofinal.celtion.dto.request.ExcepcionServicioRequestDTO;
import com.disenofinal.celtion.dto.request.ServicioRequestDTO;
import com.disenofinal.celtion.dto.response.ServicioResponseDTO;
import com.disenofinal.celtion.enums.EstadoServicioEnum;
import com.disenofinal.celtion.service.ServicioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioService servicioService;

    @PostMapping
    public ResponseEntity<ServicioResponseDTO> crearServicio(@RequestBody ServicioRequestDTO dto) {
        return ResponseEntity.ok(servicioService.crearServicio(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioResponseDTO> actualizarServicio(@PathVariable String id, @RequestBody ServicioRequestDTO dto) {
        return ResponseEntity.ok(servicioService.actualizarServicio(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioResponseDTO> obtenerServicioPorId(@PathVariable String id) {
        return ResponseEntity.ok(servicioService.obtenerServicioPorId(id));
    }

    @GetMapping("/profesional/{id}")
    public ResponseEntity<List<ServicioResponseDTO>> listarPorProfesional(@PathVariable String id) {
        return ResponseEntity.ok(servicioService.listarServiciosPorProfesional(id));
    }

    @GetMapping("/activos")
    public ResponseEntity<List<ServicioResponseDTO>> listarActivos() {
        return ResponseEntity.ok(servicioService.listarServiciosActivos());
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstado(@PathVariable String id, @RequestParam EstadoServicioEnum estado) {
        servicioService.cambiarEstadoServicio(id, estado);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/disponibilidad")
    public ResponseEntity<Void> configurarDisponibilidad(@PathVariable String id, @RequestBody DisponibilidadServicioRequestDTO dto) {
        servicioService.configurarDisponibilidad(id, dto);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/excepciones")
    public ResponseEntity<Void> agregarExcepcion(@PathVariable String id, @RequestBody ExcepcionServicioRequestDTO dto) {
        servicioService.agregarExcepcion(id, dto);
        return ResponseEntity.noContent().build();
    }
}
