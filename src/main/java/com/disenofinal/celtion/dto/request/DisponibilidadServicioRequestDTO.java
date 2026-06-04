package com.disenofinal.celtion.dto.request;

import com.disenofinal.celtion.enums.DiasSemanaEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DisponibilidadServicioRequestDTO {
    private String servicioId;
    private List<DiasSemanaEnum> diasSemana;
    private List<HorarioRequestDTO> horarios;
}
