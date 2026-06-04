package com.disenofinal.celtion.service;

import com.disenofinal.celtion.dto.request.CitaRequestDTO;
import com.disenofinal.celtion.dto.response.CalificacionResponseDTO;
import com.disenofinal.celtion.dto.response.CitaResponseDTO;
import com.disenofinal.celtion.dto.response.ServicioResponseDTO;
import com.disenofinal.celtion.dto.response.UsuarioResponseDTO;
import com.disenofinal.celtion.entity.Cita;
import com.disenofinal.celtion.entity.Servicio;
import com.disenofinal.celtion.entity.Transaccion;
import com.disenofinal.celtion.entity.Usuario;
import com.disenofinal.celtion.enums.CitaEstadoEnum;
import com.disenofinal.celtion.enums.EstadoTransaccionEnum;
import com.disenofinal.celtion.exception.ResourceNotFoundException;
import com.disenofinal.celtion.repository.CalificacionRepository;
import com.disenofinal.celtion.repository.CitaRepository;
import com.disenofinal.celtion.repository.ServicioRepository;
import com.disenofinal.celtion.repository.TransaccionRepository;
import com.disenofinal.celtion.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CitaService {

    private final CitaRepository citaRepository;
    private final ServicioRepository servicioRepository;
    private final UsuarioRepository usuarioRepository;
    private final TransaccionRepository transaccionRepository;
    private final CalificacionRepository calificacionRepository;

    public CitaResponseDTO crearCita(CitaRequestDTO dto) {
        Cita cita = new Cita();
        cita.setServicioId(dto.getServicioId());
        cita.setClienteId(dto.getClienteId());
        cita.setProfesionalId(dto.getProfesionalId());
        cita.setFechaHora(dto.getFechaHora());
        cita.setMontoPago(dto.getMontoPago());
        cita.setEstado(CitaEstadoEnum.PENDIENTE);
        cita.setPagado(false);
        Cita saved = citaRepository.save(cita);
        return mapToResponse(saved);
    }

    public CitaResponseDTO obtenerCitaPorId(String id) {
        Cita cita = citaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
        return mapToResponse(cita);
    }

    public List<CitaResponseDTO> listarCitasPorCliente(String clienteId) {
        return citaRepository.findByClienteId(clienteId).stream()
            .map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<CitaResponseDTO> listarCitasPorProfesional(String profesionalId) {
        return citaRepository.findByProfesionalId(profesionalId).stream()
            .map(this::mapToResponse).collect(Collectors.toList());
    }

    public CitaResponseDTO actualizarEstadoCita(String id, CitaEstadoEnum estado) {
        Cita cita = citaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
        cita.setEstado(estado);
        Cita saved = citaRepository.save(cita);
        return mapToResponse(saved);
    }

    public void cancelarCita(String id) {
        Cita cita = citaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
        if (Boolean.TRUE.equals(cita.getPagado())) {
            Transaccion transaccion = transaccionRepository.findByCitaId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));
            transaccion.setEstado(EstadoTransaccionEnum.REEMBOLSADA);
            transaccionRepository.save(transaccion);
        }
        cita.setEstado(CitaEstadoEnum.CANCELADA);
        citaRepository.save(cita);
    }

    public boolean verificarDisponibilidad(String profesionalId, Date fechaHora, String servicioId) {
        Date inicio = new Date(fechaHora.getTime() - 3600 * 1000);
        Date fin = new Date(fechaHora.getTime() + 3600 * 1000);
        List<Cita> citas = citaRepository.findByProfesionalIdAndFechaHoraBetween(profesionalId, inicio, fin);
        return citas.stream().noneMatch(c -> c.getEstado() != CitaEstadoEnum.CANCELADA);
    }

    public CitaResponseDTO registrarPago(String citaId, Boolean pagado, Double monto) {
        Cita cita = citaRepository.findById(citaId)
            .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
        cita.setPagado(pagado);
        if (monto != null) cita.setMontoPago(monto);
        Cita saved = citaRepository.save(cita);
        return mapToResponse(saved);
    }

    private CitaResponseDTO mapToResponse(Cita cita) {
        Servicio servicio = servicioRepository.findById(cita.getServicioId()).orElse(null);
        ServicioResponseDTO servicioDTO = mapServicio(servicio);
        Usuario cliente = usuarioRepository.findById(cita.getClienteId()).orElse(null);
        UsuarioResponseDTO clienteDTO = mapUsuario(cliente);
        Usuario profesional = usuarioRepository.findById(cita.getProfesionalId()).orElse(null);
        UsuarioResponseDTO profesionalDTO = mapUsuario(profesional);
        CalificacionResponseDTO calificacionDTO = calificacionRepository.findByCitaId(cita.getId())
            .map(cal -> new CalificacionResponseDTO(
                cal.getId(),
                null,
                mapUsuario(usuarioRepository.findById(cal.getClienteId()).orElse(null)),
                mapUsuario(usuarioRepository.findById(cal.getProfesionalId()).orElse(null)),
                mapServicio(servicioRepository.findById(cal.getServicioId()).orElse(null)),
                cal.getEstrellas(),
                cal.getComentario(),
                cal.getRespuestaProfesional(),
                cal.getEstado()
            )).orElse(null);
        return new CitaResponseDTO(
            cita.getId(),
            servicioDTO,
            clienteDTO,
            profesionalDTO,
            cita.getFechaHora(),
            cita.getEstado(),
            cita.getMontoPago(),
            cita.getPagado(),
            calificacionDTO
        );
    }

    private UsuarioResponseDTO mapUsuario(Usuario u) {
        if (u == null) return null;
        return new UsuarioResponseDTO(u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getTelefono(), u.getRol(), u.getEstado(), u.getFotoPerfil());
    }

    private ServicioResponseDTO mapServicio(Servicio s) {
        if (s == null) return null;
        UsuarioResponseDTO prof = mapUsuario(usuarioRepository.findById(s.getProfesionalId()).orElse(null));
        return new ServicioResponseDTO(s.getId(), s.getNombre(), s.getDescripcion(), s.getTipoServicio(), s.getPrecioHora(), s.getTipoPago(), s.getCalificacionPromedio(), s.getEstado(), prof);
    }
}
