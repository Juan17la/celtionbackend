package com.peciatech.celtionbackend;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {

    private final ConcurrentHashMap<String, UserReqDTO> usuarios = new ConcurrentHashMap<>();

    public String guardar(UserReqDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            return "Error: username vacio";
        }
        if (usuarios.containsKey(dto.getUsername().toLowerCase().trim())) {
            return "Error: usuario ya existe";
        }
        usuarios.put(dto.getUsername().toLowerCase().trim(), dto);
        return "Usuario creado exitosamente: " + dto.getUsername();
    }

    public List<UserReqDTO> listarTodos() {
        return new ArrayList<>(usuarios.values());
    }

    public UserReqDTO buscarPorUsername(String username) {
        if (username == null) return null;
        return usuarios.get(username.toLowerCase().trim());
    }

    public boolean eliminar(String username) {
        if (username == null) return false;
        return usuarios.remove(username.toLowerCase().trim()) != null;
    }

    public boolean existe(String username) {
        if (username == null) return false;
        return usuarios.containsKey(username.toLowerCase().trim());
    }

    public void limpiar() {
        usuarios.clear();
    }
}
