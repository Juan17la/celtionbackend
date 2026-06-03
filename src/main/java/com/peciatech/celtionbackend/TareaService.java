package com.peciatech.celtionbackend;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    private final TareaRepository repo;

    public TareaService(TareaRepository repo) {
        this.repo = repo;
    }

    public String crearTarea(TareaReqDTO dto) {
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            return "Error: nombre de tarea no puede estar vacio";
        }
        if (dto.getDescripcion() == null || dto.getDescripcion().isBlank()) {
            return "Error: descripcion de tarea no puede estar vacia";
        }

        if (repo.existeTarea(dto).equals("pasa")) {
            return "Error: esta tarea ya existe";
        }

        return repo.guardar(dto);
    }

    public List<TareaReqDTO> listarTareas() {
        return repo.listarTodas();
    }

    public TareaReqDTO obtenerTarea(String nombre) {
        return repo.buscarPorNombre(nombre);
    }

    public String eliminarTarea(String nombre) {
        boolean eliminado = repo.eliminar(nombre);
        return eliminado ? "Tarea eliminada: " + nombre : "Error: tarea no encontrada";
    }
}
