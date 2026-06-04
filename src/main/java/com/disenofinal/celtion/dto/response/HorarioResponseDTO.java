package com.disenofinal.celtion.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HorarioResponseDTO {
    private String id;
    private Date horaInicio;
    private Date horaFinal;
    private Integer intervaloMinutos;
}
