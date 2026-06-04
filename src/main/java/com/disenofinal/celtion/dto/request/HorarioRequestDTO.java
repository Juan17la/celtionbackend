package com.disenofinal.celtion.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HorarioRequestDTO {
    private Date horaInicio;
    private Date horaFinal;
    private Integer intervaloMinutos;
}
