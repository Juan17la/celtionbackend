package com.disenofinal.celtion.service;

import com.disenofinal.celtion.dto.request.UsuarioRequestDTO;
import com.disenofinal.celtion.dto.response.UsuarioResponseDTO;
import com.disenofinal.celtion.entity.Usuario;
import com.disenofinal.celtion.enums.EstadoUsuarioEnum;
import com.disenofinal.celtion.enums.RolUsuarioEnum;
import com.disenofinal.celtion.exception.BusinessException;
import com.disenofinal.celtion.exception.ResourceNotFoundException;
import com.disenofinal.celtion.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioResponseDTO registrarUsuario(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Email ya registrado");
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        usuario.setEmail(dto.getEmail());
        usuario.setContrasena(dto.getContrasena());
        usuario.setTelefono(dto.getTelefono());
        usuario.setRol(dto.getRol());
        usuario.setBiografia(dto.getBiografia());
        usuario.setFechaNacimiento(dto.getFechaNacimiento());
        usuario.setEstado(EstadoUsuarioEnum.ACTIVO);
        Usuario saved = usuarioRepository.save(usuario);
        return mapToResponse(saved);
    }

    public UsuarioResponseDTO actualizarUsuario(String id, UsuarioRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        usuario.setEmail(dto.getEmail());
        if (dto.getContrasena() != null) usuario.setContrasena(dto.getContrasena());
        usuario.setTelefono(dto.getTelefono());
        usuario.setRol(dto.getRol());
        usuario.setBiografia(dto.getBiografia());
        usuario.setFechaNacimiento(dto.getFechaNacimiento());
        Usuario saved = usuarioRepository.save(usuario);
        return mapToResponse(saved);
    }

    public UsuarioResponseDTO obtenerUsuarioPorId(String id) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        return mapToResponse(usuario);
    }

    public List<UsuarioResponseDTO> listarPorRol(RolUsuarioEnum rol) {
        return usuarioRepository.findByRol(rol).stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    public List<UsuarioResponseDTO> listarProfesionales() {
        return usuarioRepository.findAllByRolAndEstado(RolUsuarioEnum.PROFESIONAL, EstadoUsuarioEnum.ACTIVO)
            .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public void cambiarEstado(String id, EstadoUsuarioEnum estado) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        usuario.setEstado(estado);
        usuarioRepository.save(usuario);
    }

    public void actualizarFotoPerfil(String id, String urlFoto) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        usuario.setFotoPerfil(urlFoto);
        usuarioRepository.save(usuario);
    }

    public void eliminarUsuario(String id) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        usuario.setEstado(EstadoUsuarioEnum.INACTIVO);
        usuarioRepository.save(usuario);
    }

    private UsuarioResponseDTO mapToResponse(Usuario usuario) {
        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getEmail(),
            usuario.getTelefono(),
            usuario.getRol(),
            usuario.getEstado(),
            usuario.getFotoPerfil()
        );
    }
}
