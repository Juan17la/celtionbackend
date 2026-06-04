package com.disenofinal.celtion.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReasignacionRequestDTO {
    private String citaOriginalId;
    private String citaNuevaId;
    private String motivo;
}
