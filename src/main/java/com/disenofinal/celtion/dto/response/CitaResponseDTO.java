package com.disenofinal.celtion.dto.response;

import com.disenofinal.celtion.enums.CitaEstadoEnum;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaResponseDTO {
    private String id;
    private ServicioResponseDTO servicio;
    private UsuarioResponseDTO cliente;
    private UsuarioResponseDTO profesional;
    private Date fechaHora;
    private CitaEstadoEnum estado;
    private Double montoPago;
    private Boolean pagado;
    @JsonIgnoreProperties({"cita"})
    private CalificacionResponseDTO calificacion;
}
