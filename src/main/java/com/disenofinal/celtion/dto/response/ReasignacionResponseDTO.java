package com.disenofinal.celtion.dto.response;

import com.disenofinal.celtion.enums.EstadoReasignacionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReasignacionResponseDTO {
    private String id;
    private CitaResponseDTO citaOriginal;
    private CitaResponseDTO citaNueva;
    private String motivo;
    private EstadoReasignacionEnum estado;
}
