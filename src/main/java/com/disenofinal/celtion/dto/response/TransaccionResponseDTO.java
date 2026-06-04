package com.disenofinal.celtion.dto.response;

import com.disenofinal.celtion.enums.EstadoTransaccionEnum;
import com.disenofinal.celtion.enums.TipoOperacionTransaccionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransaccionResponseDTO {
    private String id;
    private CitaResponseDTO cita;
    private UsuarioResponseDTO usuario;
    private Double monto;
    private EstadoTransaccionEnum estado;
    private TipoOperacionTransaccionEnum tipoOperacion;
}
