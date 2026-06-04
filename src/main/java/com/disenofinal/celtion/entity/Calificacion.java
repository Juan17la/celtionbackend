package com.disenofinal.celtion.entity;

import com.disenofinal.celtion.enums.EstadoCalificacionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "calificaciones")
public class Calificacion {
    @Id
    private String id;
    private String citaId;
    private String clienteId;
    private String profesionalId;
    private String servicioId;
    private Integer estrellas;
    private String comentario;
    private String respuestaProfesional;
    private EstadoCalificacionEnum estado;
}
