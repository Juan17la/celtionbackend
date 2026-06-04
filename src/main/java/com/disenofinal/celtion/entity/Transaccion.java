package com.disenofinal.celtion.entity;

import com.disenofinal.celtion.enums.EstadoTransaccionEnum;
import com.disenofinal.celtion.enums.TipoOperacionTransaccionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "transacciones")
public class Transaccion {
    @Id
    private String id;
    private String citaId;
    private String usuarioId;
    private Double monto;
    private EstadoTransaccionEnum estado;
    private TipoOperacionTransaccionEnum tipoOperacion;
}
