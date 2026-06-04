package com.disenofinal.celtion.service;

import com.disenofinal.celtion.dto.request.DisponibilidadServicioRequestDTO;
import com.disenofinal.celtion.dto.request.ExcepcionServicioRequestDTO;
import com.disenofinal.celtion.dto.request.ServicioRequestDTO;
import com.disenofinal.celtion.dto.response.ServicioResponseDTO;
import com.disenofinal.celtion.dto.response.UsuarioResponseDTO;
import com.disenofinal.celtion.entity.DisponibilidadServicio;
import com.disenofinal.celtion.entity.ExcepcionServicio;
import com.disenofinal.celtion.entity.Horario;
import com.disenofinal.celtion.entity.Servicio;
import com.disenofinal.celtion.entity.Usuario;
import com.disenofinal.celtion.enums.EstadoServicioEnum;
import com.disenofinal.celtion.exception.ResourceNotFoundException;
import com.disenofinal.celtion.repository.CalificacionRepository;
import com.disenofinal.celtion.repository.DisponibilidadServicioRepository;
import com.disenofinal.celtion.repository.ExcepcionServicioRepository;
import com.disenofinal.celtion.repository.HorarioRepository;
import com.disenofinal.celtion.repository.ServicioRepository;
import com.disenofinal.celtion.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicioService {

    private final ServicioRepository servicioRepository;
    private final UsuarioRepository usuarioRepository;
    private final CalificacionRepository calificacionRepository;
    private final ExcepcionServicioRepository excepcionServicioRepository;
    private final DisponibilidadServicioRepository disponibilidadServicioRepository;
    private final HorarioRepository horarioRepository;

    public ServicioResponseDTO crearServicio(ServicioRequestDTO dto) {
        Servicio servicio = new Servicio();
        servicio.setNombre(dto.getNombre());
        servicio.setDescripcion(dto.getDescripcion());
        servicio.setTipoServicio(dto.getTipoServicio());
        servicio.setPrecioHora(dto.getPrecioHora());
        servicio.setTipoPago(dto.getTipoPago());
        servicio.setProfesionalId(dto.getProfesionalId());
        servicio.setCalificacionPromedio(0.0);
        servicio.setEstado(EstadoServicioEnum.ACTIVO);
        Servicio saved = servicioRepository.save(servicio);
        return mapToResponse(saved);
    }

    public ServicioResponseDTO actualizarServicio(String id, ServicioRequestDTO dto) {
        Servicio servicio = servicioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado"));
        servicio.setNombre(dto.getNombre());
        servicio.setDescripcion(dto.getDescripcion());
        servicio.setTipoServicio(dto.getTipoServicio());
        servicio.setPrecioHora(dto.getPrecioHora());
        servicio.setTipoPago(dto.getTipoPago());
        servicio.setProfesionalId(dto.getProfesionalId());
        Servicio saved = servicioRepository.save(servicio);
        return mapToResponse(saved);
    }

    public ServicioResponseDTO obtenerServicioPorId(String id) {
        Servicio servicio = servicioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado"));
        return mapToResponse(servicio);
    }

    public List<ServicioResponseDTO> listarServiciosPorProfesional(String profesionalId) {
        return servicioRepository.findByProfesionalId(profesionalId).stream()
            .map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<ServicioResponseDTO> listarServiciosActivos() {
        return servicioRepository.findByEstado(EstadoServicioEnum.ACTIVO).stream()
            .map(this::mapToResponse).collect(Collectors.toList());
    }

    public void cambiarEstadoServicio(String id, EstadoServicioEnum estado) {
        Servicio servicio = servicioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado"));
        servicio.setEstado(estado);
        servicioRepository.save(servicio);
    }

    public void actualizarCalificacionPromedio(String servicioId) {
        Servicio servicio = servicioRepository.findById(servicioId)
            .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado"));
        Double promedio = calificacionRepository.findAverageEstrellasByProfesionalId(servicio.getProfesionalId()).orElse(0.0);
        servicio.setCalificacionPromedio(promedio);
        servicioRepository.save(servicio);
    }

    public void configurarDisponibilidad(String servicioId, DisponibilidadServicioRequestDTO dto) {
        servicioRepository.findById(servicioId)
            .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado"));

        disponibilidadServicioRepository.findByServicioId(servicioId).ifPresent(d -> {
            horarioRepository.findByDisponibilidadServicioId(d.getId()).forEach(horarioRepository::delete);
            disponibilidadServicioRepository.delete(d);
        });

        DisponibilidadServicio disp = new DisponibilidadServicio();
        disp.setServicioId(servicioId);
        disp.setDiasSemana(dto.getDiasSemana());
        DisponibilidadServicio savedDisp = disponibilidadServicioRepository.save(disp);

        if (dto.getHorarios() != null) {
            for (var h : dto.getHorarios()) {
                Horario horario = new Horario();
                horario.setDisponibilidadServicioId(savedDisp.getId());
                horario.setHoraInicio(h.getHoraInicio());
                horario.setHoraFinal(h.getHoraFinal());
                horario.setIntervaloMinutos(h.getIntervaloMinutos());
                horarioRepository.save(horario);
            }
        }
    }

    public void agregarExcepcion(String servicioId, ExcepcionServicioRequestDTO dto) {
        servicioRepository.findById(servicioId)
            .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado"));
        ExcepcionServicio excepcion = new ExcepcionServicio();
        excepcion.setServicioId(servicioId);
        excepcion.setTipo(dto.getTipo());
        excepcion.setFechaInicio(dto.getFechaInicio());
        excepcion.setFechaFinal(dto.getFechaFinal());
        excepcion.setDescripcion(dto.getDescripcion());
        excepcionServicioRepository.save(excepcion);
    }

    private ServicioResponseDTO mapToResponse(Servicio servicio) {
        UsuarioResponseDTO profesional = usuarioRepository.findById(servicio.getProfesionalId())
            .map(u -> new UsuarioResponseDTO(u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getTelefono(), u.getRol(), u.getEstado(), u.getFotoPerfil()))
            .orElse(null);
        return new ServicioResponseDTO(
            servicio.getId(),
            servicio.getNombre(),
            servicio.getDescripcion(),
            servicio.getTipoServicio(),
            servicio.getPrecioHora(),
            servicio.getTipoPago(),
            servicio.getCalificacionPromedio(),
            servicio.getEstado(),
            profesional
        );
    }
}
