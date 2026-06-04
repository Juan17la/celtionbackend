package com.disenofinal.celtion.dto.request;

import com.disenofinal.celtion.enums.TipoOperacionTransaccionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransaccionRequestDTO {
    private String citaId;
    private String usuarioId;
    private Double monto;
    private TipoOperacionTransaccionEnum tipoOperacion;
}
