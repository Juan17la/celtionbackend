package com.disenofinal.celtion.dto.response;

import com.disenofinal.celtion.enums.EstadoCalificacionEnum;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalificacionResponseDTO {
    private String id;
    @JsonIgnoreProperties({"calificacion"})
    private CitaResponseDTO cita;
    private UsuarioResponseDTO cliente;
    private UsuarioResponseDTO profesional;
    private ServicioResponseDTO servicio;
    private Integer estrellas;
    private String comentario;
    private String respuestaProfesional;
    private EstadoCalificacionEnum estado;
}
