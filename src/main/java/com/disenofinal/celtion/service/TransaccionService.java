package com.disenofinal.celtion.service;

import com.disenofinal.celtion.dto.request.TransaccionRequestDTO;
import com.disenofinal.celtion.dto.response.CitaResponseDTO;
import com.disenofinal.celtion.dto.response.ServicioResponseDTO;
import com.disenofinal.celtion.dto.response.TransaccionResponseDTO;
import com.disenofinal.celtion.dto.response.UsuarioResponseDTO;
import com.disenofinal.celtion.entity.Cita;
import com.disenofinal.celtion.entity.Servicio;
import com.disenofinal.celtion.entity.Transaccion;
import com.disenofinal.celtion.entity.Usuario;
import com.disenofinal.celtion.enums.EstadoTransaccionEnum;
import com.disenofinal.celtion.enums.TipoOperacionTransaccionEnum;
import com.disenofinal.celtion.exception.ResourceNotFoundException;
import com.disenofinal.celtion.repository.CitaRepository;
import com.disenofinal.celtion.repository.ServicioRepository;
import com.disenofinal.celtion.repository.TransaccionRepository;
import com.disenofinal.celtion.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransaccionService {

    private final TransaccionRepository transaccionRepository;
    private final CitaRepository citaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ServicioRepository servicioRepository;

    public TransaccionResponseDTO crearTransaccion(TransaccionRequestDTO dto) {
        Transaccion t = new Transaccion();
        t.setCitaId(dto.getCitaId());
        t.setUsuarioId(dto.getUsuarioId());
        t.setMonto(dto.getMonto());
        t.setTipoOperacion(dto.getTipoOperacion());
        t.setEstado(EstadoTransaccionEnum.PENDIENTE);
        Transaccion saved = transaccionRepository.save(t);
        return mapToResponse(saved);
    }

    public TransaccionResponseDTO obtenerTransaccionPorCita(String citaId) {
        Transaccion t = transaccionRepository.findByCitaId(citaId)
            .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));
        return mapToResponse(t);
    }

    public List<TransaccionResponseDTO> listarTransaccionesPorUsuario(String usuarioId) {
        return transaccionRepository.findByUsuarioId(usuarioId).stream()
            .map(this::mapToResponse).collect(Collectors.toList());
    }

    public TransaccionResponseDTO actualizarEstadoTransaccion(String id, EstadoTransaccionEnum estado) {
        Transaccion t = transaccionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));
        t.setEstado(estado);
        Transaccion saved = transaccionRepository.save(t);
        return mapToResponse(saved);
    }

    public void procesarReembolso(String citaId) {
        Transaccion t = transaccionRepository.findByCitaId(citaId)
            .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));
        t.setEstado(EstadoTransaccionEnum.REEMBOLSADA);
        t.setTipoOperacion(TipoOperacionTransaccionEnum.REEMBOLSO);
        transaccionRepository.save(t);
    }

    private TransaccionResponseDTO mapToResponse(Transaccion t) {
        Cita cita = citaRepository.findById(t.getCitaId()).orElse(null);
        CitaResponseDTO citaDTO = null;
        if (cita != null) {
            Servicio servicio = servicioRepository.findById(cita.getServicioId()).orElse(null);
            ServicioResponseDTO servicioDTO = null;
            if (servicio != null) {
                Usuario prof = usuarioRepository.findById(servicio.getProfesionalId()).orElse(null);
                UsuarioResponseDTO profDTO = prof != null ? mapUsuario(prof) : null;
                servicioDTO = new ServicioResponseDTO(servicio.getId(), servicio.getNombre(), servicio.getDescripcion(), servicio.getTipoServicio(), servicio.getPrecioHora(), servicio.getTipoPago(), servicio.getCalificacionPromedio(), servicio.getEstado(), profDTO);
            }
            Usuario cliente = usuarioRepository.findById(cita.getClienteId()).orElse(null);
            UsuarioResponseDTO clienteDTO = cliente != null ? mapUsuario(cliente) : null;
            Usuario profCita = usuarioRepository.findById(cita.getProfesionalId()).orElse(null);
            UsuarioResponseDTO profCitaDTO = profCita != null ? mapUsuario(profCita) : null;
            citaDTO = new CitaResponseDTO(cita.getId(), servicioDTO, clienteDTO, profCitaDTO, cita.getFechaHora(), cita.getEstado(), cita.getMontoPago(), cita.getPagado(), null);
        }
        Usuario usuario = usuarioRepository.findById(t.getUsuarioId()).orElse(null);
        UsuarioResponseDTO usuarioDTO = mapUsuario(usuario);
        return new TransaccionResponseDTO(t.getId(), citaDTO, usuarioDTO, t.getMonto(), t.getEstado(), t.getTipoOperacion());
    }

    private UsuarioResponseDTO mapUsuario(Usuario u) {
        if (u == null) return null;
        return new UsuarioResponseDTO(u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getTelefono(), u.getRol(), u.getEstado(), u.getFotoPerfil());
    }
}
