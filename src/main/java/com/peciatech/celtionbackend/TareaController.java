package com.peciatech.celtionbackend;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prueba")
public class TareaController {

    private final TareaService servicio;

    public TareaController(TareaService servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/tarea")
    public String crearTarea(@RequestBody TareaReqDTO dto) {
        return servicio.crearTarea(dto);
    }

    @GetMapping("/tareas")
    public List<TareaReqDTO> listarTareas() {
        return servicio.listarTareas();
    }

    @GetMapping("/tarea/{nombre}")
    public TareaReqDTO obtenerTarea(@PathVariable String nombre) {
        return servicio.obtenerTarea(nombre);
    }

    @DeleteMapping("/tarea/{nombre}")
    public String eliminarTarea(@PathVariable String nombre) {
        return servicio.eliminarTarea(nombre);
    }
}
