package com.peciatech.celtionbackend;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TareaRepository {

    private final ConcurrentHashMap<String, TareaReqDTO> tareas = new ConcurrentHashMap<>();

    public String guardar(TareaReqDTO dto) {
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            return "Error: nombre de tarea vacio";
        }
        tareas.put(dto.getNombre().toLowerCase().trim(), dto);
        return "Tarea guardada exitosamente: " + dto.getNombre();
    }

    public String existeTarea(TareaReqDTO dto) {
        if (dto.getNombre() == null) return "noExiste";
        return tareas.containsKey(dto.getNombre().toLowerCase().trim()) ? "pasa" : "noExiste";
    }

    public List<TareaReqDTO> listarTodas() {
        return new ArrayList<>(tareas.values());
    }

    public TareaReqDTO buscarPorNombre(String nombre) {
        return tareas.get(nombre.toLowerCase().trim());
    }

    public boolean eliminar(String nombre) {
        return tareas.remove(nombre.toLowerCase().trim()) != null;
    }

    public void limpiar() {
        tareas.clear();
    }
}
