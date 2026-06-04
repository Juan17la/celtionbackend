package com.disenofinal.celtion.service;

import com.disenofinal.celtion.dto.request.ReasignacionRequestDTO;
import com.disenofinal.celtion.dto.response.CitaResponseDTO;
import com.disenofinal.celtion.dto.response.ReasignacionResponseDTO;
import com.disenofinal.celtion.dto.response.ServicioResponseDTO;
import com.disenofinal.celtion.dto.response.UsuarioResponseDTO;
import com.disenofinal.celtion.entity.Cita;
import com.disenofinal.celtion.entity.Reasignacion;
import com.disenofinal.celtion.entity.Servicio;
import com.disenofinal.celtion.entity.Usuario;
import com.disenofinal.celtion.enums.CitaEstadoEnum;
import com.disenofinal.celtion.enums.EstadoReasignacionEnum;
import com.disenofinal.celtion.exception.ResourceNotFoundException;
import com.disenofinal.celtion.repository.CitaRepository;
import com.disenofinal.celtion.repository.ReasignacionRepository;
import com.disenofinal.celtion.repository.ServicioRepository;
import com.disenofinal.celtion.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReasignacionService {

    private final ReasignacionRepository reasignacionRepository;
    private final CitaRepository citaRepository;
    private final ServicioRepository servicioRepository;
    private final UsuarioRepository usuarioRepository;

    public ReasignacionResponseDTO crearReasignacion(ReasignacionRequestDTO dto) {
        citaRepository.findById(dto.getCitaOriginalId())
            .orElseThrow(() -> new ResourceNotFoundException("Cita original no encontrada"));
        citaRepository.findById(dto.getCitaNuevaId())
            .orElseThrow(() -> new ResourceNotFoundException("Cita nueva no encontrada"));
        Reasignacion r = new Reasignacion();
        r.setCitaOriginalId(dto.getCitaOriginalId());
        r.setCitaNuevaId(dto.getCitaNuevaId());
        r.setMotivo(dto.getMotivo());
        r.setEstado(EstadoReasignacionEnum.PENDIENTE);
        Reasignacion saved = reasignacionRepository.save(r);
        return mapToResponse(saved);
    }

    public ReasignacionResponseDTO aprobarReasignacion(String id) {
        Reasignacion r = reasignacionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reasignación no encontrada"));
        r.setEstado(EstadoReasignacionEnum.APROBADA);
        Cita original = citaRepository.findById(r.getCitaOriginalId())
            .orElseThrow(() -> new ResourceNotFoundException("Cita original no encontrada"));
        original.setEstado(CitaEstadoEnum.REASIGNADA);
        citaRepository.save(original);
        Reasignacion saved = reasignacionRepository.save(r);
        return mapToResponse(saved);
    }

    public ReasignacionResponseDTO rechazarReasignacion(String id) {
        Reasignacion r = reasignacionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reasignación no encontrada"));
        r.setEstado(EstadoReasignacionEnum.RECHAZADA);
        Reasignacion saved = reasignacionRepository.save(r);
        return mapToResponse(saved);
    }

    public ReasignacionResponseDTO obtenerReasignacionPorCita(String citaOriginalId) {
        Reasignacion r = reasignacionRepository.findByCitaOriginalId(citaOriginalId)
            .orElseThrow(() -> new ResourceNotFoundException("Reasignación no encontrada"));
        return mapToResponse(r);
    }

    public List<ReasignacionResponseDTO> listarReasignacionesPorEstado(EstadoReasignacionEnum estado) {
        return reasignacionRepository.findByEstado(estado).stream()
            .map(this::mapToResponse).collect(Collectors.toList());
    }

    private ReasignacionResponseDTO mapToResponse(Reasignacion r) {
        CitaResponseDTO originalDTO = mapCita(citaRepository.findById(r.getCitaOriginalId()).orElse(null));
        CitaResponseDTO nuevaDTO = mapCita(citaRepository.findById(r.getCitaNuevaId()).orElse(null));
        return new ReasignacionResponseDTO(r.getId(), originalDTO, nuevaDTO, r.getMotivo(), r.getEstado());
    }

    private CitaResponseDTO mapCita(Cita cita) {
        if (cita == null) return null;
        Servicio servicio = servicioRepository.findById(cita.getServicioId()).orElse(null);
        ServicioResponseDTO servicioDTO = null;
        if (servicio != null) {
            Usuario prof = usuarioRepository.findById(servicio.getProfesionalId()).orElse(null);
            UsuarioResponseDTO profDTO = prof != null ? mapUsuario(prof) : null;
            servicioDTO = new ServicioResponseDTO(servicio.getId(), servicio.getNombre(), servicio.getDescripcion(), servicio.getTipoServicio(), servicio.getPrecioHora(), servicio.getTipoPago(), servicio.getCalificacionPromedio(), servicio.getEstado(), profDTO);
        }
        Usuario cliente = usuarioRepository.findById(cita.getClienteId()).orElse(null);
        UsuarioResponseDTO clienteDTO = cliente != null ? mapUsuario(cliente) : null;
        Usuario profesional = usuarioRepository.findById(cita.getProfesionalId()).orElse(null);
        UsuarioResponseDTO profesionalDTO = profesional != null ? mapUsuario(profesional) : null;
        return new CitaResponseDTO(cita.getId(), servicioDTO, clienteDTO, profesionalDTO, cita.getFechaHora(), cita.getEstado(), cita.getMontoPago(), cita.getPagado(), null);
    }

    private UsuarioResponseDTO mapUsuario(Usuario u) {
        if (u == null) return null;
        return new UsuarioResponseDTO(u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getTelefono(), u.getRol(), u.getEstado(), u.getFotoPerfil());
    }
}
