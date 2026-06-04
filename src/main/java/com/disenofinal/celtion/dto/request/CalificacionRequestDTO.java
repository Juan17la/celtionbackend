package com.disenofinal.celtion.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalificacionRequestDTO {
    private String citaId;
    private String clienteId;
    private String profesionalId;
    private String servicioId;
    private Integer estrellas;
    private String comentario;
}
