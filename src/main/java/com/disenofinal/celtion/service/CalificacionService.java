package com.disenofinal.celtion.service;

import com.disenofinal.celtion.dto.request.CalificacionRequestDTO;
import com.disenofinal.celtion.dto.response.CalificacionResponseDTO;
import com.disenofinal.celtion.dto.response.CitaResponseDTO;
import com.disenofinal.celtion.dto.response.ServicioResponseDTO;
import com.disenofinal.celtion.dto.response.UsuarioResponseDTO;
import com.disenofinal.celtion.entity.Calificacion;
import com.disenofinal.celtion.entity.Cita;
import com.disenofinal.celtion.entity.Servicio;
import com.disenofinal.celtion.entity.Usuario;
import com.disenofinal.celtion.enums.EstadoCalificacionEnum;
import com.disenofinal.celtion.exception.ResourceNotFoundException;
import com.disenofinal.celtion.repository.CalificacionRepository;
import com.disenofinal.celtion.repository.CitaRepository;
import com.disenofinal.celtion.repository.ServicioRepository;
import com.disenofinal.celtion.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CalificacionService {

    private final CalificacionRepository calificacionRepository;
    private final CitaRepository citaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ServicioRepository servicioRepository;

    public CalificacionResponseDTO crearCalificacion(CalificacionRequestDTO dto) {
        citaRepository.findById(dto.getCitaId())
            .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
        Calificacion cal = new Calificacion();
        cal.setCitaId(dto.getCitaId());
        cal.setClienteId(dto.getClienteId());
        cal.setProfesionalId(dto.getProfesionalId());
        cal.setServicioId(dto.getServicioId());
        cal.setEstrellas(dto.getEstrellas());
        cal.setComentario(dto.getComentario());
        cal.setEstado(EstadoCalificacionEnum.PENDIENTE);
        Calificacion saved = calificacionRepository.save(cal);
        return mapToResponse(saved);
    }

    public CalificacionResponseDTO responderCalificacion(String id, String respuestaProfesional) {
        Calificacion cal = calificacionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Calificación no encontrada"));
        cal.setRespuestaProfesional(respuestaProfesional);
        Calificacion saved = calificacionRepository.save(cal);
        return mapToResponse(saved);
    }

    public CalificacionResponseDTO obtenerCalificacionPorCita(String citaId) {
        Calificacion cal = calificacionRepository.findByCitaId(citaId)
            .orElseThrow(() -> new ResourceNotFoundException("Calificación no encontrada"));
        return mapToResponse(cal);
    }

    public List<CalificacionResponseDTO> listarCalificacionesPorProfesional(String profesionalId) {
        return calificacionRepository.findByProfesionalId(profesionalId).stream()
            .map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<CalificacionResponseDTO> listarCalificacionesPorServicio(String servicioId) {
        return calificacionRepository.findByServicioId(servicioId).stream()
            .map(this::mapToResponse).collect(Collectors.toList());
    }

    public Double calcularPromedioEstrellas(String profesionalId) {
        return calificacionRepository.findAverageEstrellasByProfesionalId(profesionalId).orElse(0.0);
    }

    public CalificacionResponseDTO cambiarEstadoCalificacion(String id, EstadoCalificacionEnum estado) {
        Calificacion cal = calificacionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Calificación no encontrada"));
        cal.setEstado(estado);
        Calificacion saved = calificacionRepository.save(cal);
        return mapToResponse(saved);
    }

    private CalificacionResponseDTO mapToResponse(Calificacion cal) {
        Cita cita = citaRepository.findById(cal.getCitaId()).orElse(null);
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
            Usuario profesional = usuarioRepository.findById(cita.getProfesionalId()).orElse(null);
            UsuarioResponseDTO profesionalDTO = profesional != null ? mapUsuario(profesional) : null;
            citaDTO = new CitaResponseDTO(cita.getId(), servicioDTO, clienteDTO, profesionalDTO, cita.getFechaHora(), cita.getEstado(), cita.getMontoPago(), cita.getPagado(), null);
        }
        Usuario cliente = usuarioRepository.findById(cal.getClienteId()).orElse(null);
        UsuarioResponseDTO clienteDTO = cliente != null ? mapUsuario(cliente) : null;
        Usuario profesional = usuarioRepository.findById(cal.getProfesionalId()).orElse(null);
        UsuarioResponseDTO profesionalDTO = profesional != null ? mapUsuario(profesional) : null;
        Servicio servicio = servicioRepository.findById(cal.getServicioId()).orElse(null);
        ServicioResponseDTO servicioDTO = null;
        if (servicio != null) {
            Usuario prof = usuarioRepository.findById(servicio.getProfesionalId()).orElse(null);
            UsuarioResponseDTO profDTO = prof != null ? mapUsuario(prof) : null;
            servicioDTO = new ServicioResponseDTO(servicio.getId(), servicio.getNombre(), servicio.getDescripcion(), servicio.getTipoServicio(), servicio.getPrecioHora(), servicio.getTipoPago(), servicio.getCalificacionPromedio(), servicio.getEstado(), profDTO);
        }
        return new CalificacionResponseDTO(
            cal.getId(),
            citaDTO,
            clienteDTO,
            profesionalDTO,
            servicioDTO,
            cal.getEstrellas(),
            cal.getComentario(),
            cal.getRespuestaProfesional(),
            cal.getEstado()
        );
    }

    private UsuarioResponseDTO mapUsuario(Usuario u) {
        if (u == null) return null;
        return new UsuarioResponseDTO(u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getTelefono(), u.getRol(), u.getEstado(), u.getFotoPerfil());
    }
}
