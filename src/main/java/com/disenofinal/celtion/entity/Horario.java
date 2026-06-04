package com.disenofinal.celtion.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "horarios")
public class Horario {
    @Id
    private String id;
    private String disponibilidadServicioId;
    private Date horaInicio;
    private Date horaFinal;
    private Integer intervaloMinutos;
}
