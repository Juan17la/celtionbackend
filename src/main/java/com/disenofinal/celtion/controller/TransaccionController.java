package com.disenofinal.celtion.controller;

import com.disenofinal.celtion.dto.request.TransaccionRequestDTO;
import com.disenofinal.celtion.dto.response.TransaccionResponseDTO;
import com.disenofinal.celtion.enums.EstadoTransaccionEnum;
import com.disenofinal.celtion.service.TransaccionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transacciones")
@RequiredArgsConstructor
public class TransaccionController {

    private final TransaccionService transaccionService;

    @PostMapping
    public ResponseEntity<TransaccionResponseDTO> crearTransaccion(@RequestBody TransaccionRequestDTO dto) {
        return ResponseEntity.ok(transaccionService.crearTransaccion(dto));
    }

    @GetMapping("/cita/{citaId}")
    public ResponseEntity<TransaccionResponseDTO> obtenerPorCita(@PathVariable String citaId) {
        return ResponseEntity.ok(transaccionService.obtenerTransaccionPorCita(citaId));
    }

    @GetMapping("/usuario/{id}")
    public ResponseEntity<List<TransaccionResponseDTO>> listarPorUsuario(@PathVariable String id) {
        return ResponseEntity.ok(transaccionService.listarTransaccionesPorUsuario(id));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<TransaccionResponseDTO> actualizarEstado(@PathVariable String id, @RequestParam EstadoTransaccionEnum estado) {
        return ResponseEntity.ok(transaccionService.actualizarEstadoTransaccion(id, estado));
    }

    @PostMapping("/reembolso/{citaId}")
    public ResponseEntity<Void> procesarReembolso(@PathVariable String citaId) {
        transaccionService.procesarReembolso(citaId);
        return ResponseEntity.noContent().build();
    }
}
