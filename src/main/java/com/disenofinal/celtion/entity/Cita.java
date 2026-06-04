package com.disenofinal.celtion.entity;

import com.disenofinal.celtion.enums.CitaEstadoEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "citas")
public class Cita {
    @Id
    private String id;
    private String servicioId;
    private String clienteId;
    private String profesionalId;
    private Date fechaHora;
    private CitaEstadoEnum estado;
    private Double montoPago;
    private Boolean pagado;
}
