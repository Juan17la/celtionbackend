package com.disenofinal.celtion.dto.response;

import com.disenofinal.celtion.enums.DiasSemanaEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DisponibilidadResponseDTO {
    private List<DiasSemanaEnum> diasSemana;
    private Map<DiasSemanaEnum, List<HorarioResponseDTO>> horariosPorDia;
}
