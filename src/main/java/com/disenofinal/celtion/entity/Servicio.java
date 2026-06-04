package com.disenofinal.celtion.entity;

import com.disenofinal.celtion.enums.EstadoServicioEnum;
import com.disenofinal.celtion.enums.TipoPagoEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "servicios")
public class Servicio {
    @Id
    private String id;
    private String nombre;
    private String descripcion;
    private String tipoServicio;
    private Double precioHora;
    private TipoPagoEnum tipoPago;
    private String profesionalId;
    private Double calificacionPromedio;
    private EstadoServicioEnum estado;
}
