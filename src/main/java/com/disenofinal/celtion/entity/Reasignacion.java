package com.disenofinal.celtion.entity;

import com.disenofinal.celtion.enums.EstadoReasignacionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "reasignaciones")
public class Reasignacion {
    @Id
    private String id;
    private String citaOriginalId;
    private String citaNuevaId;
    private String motivo;
    private EstadoReasignacionEnum estado;
}
