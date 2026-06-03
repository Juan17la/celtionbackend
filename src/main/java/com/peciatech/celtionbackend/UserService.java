package com.peciatech.celtionbackend;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String crearUsuario(UserReqDTO dto) {
        if (dto.getEmail() == null || !dto.getEmail().contains("@")) {
            return "Error: email invalido";
        }
        if (dto.getRole() == null || dto.getRole().isBlank()) {
            dto.setRole("USER");
        }
        return userRepository.guardar(dto);
    }

    public List<UserReqDTO> listarUsuarios() {
        return userRepository.listarTodos();
    }

    public UserReqDTO obtenerUsuario(String username) {
        return userRepository.buscarPorUsername(username);
    }

    public String eliminarUsuario(String username) {
        boolean eliminado = userRepository.eliminar(username);
        return eliminado ? "Usuario eliminado: " + username : "Error: usuario no encontrado";
    }
}
