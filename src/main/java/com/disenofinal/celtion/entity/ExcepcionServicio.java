package com.disenofinal.celtion.entity;

import com.disenofinal.celtion.enums.TipoExcepcionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "excepciones_servicio")
public class ExcepcionServicio {
    @Id
    private String id;
    private String servicioId;
    private TipoExcepcionEnum tipo;
    private Date fechaInicio;
    private Date fechaFinal;
    private String descripcion;
}
