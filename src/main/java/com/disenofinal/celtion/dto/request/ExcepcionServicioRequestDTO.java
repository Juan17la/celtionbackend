package com.disenofinal.celtion.dto.request;

import com.disenofinal.celtion.enums.TipoExcepcionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExcepcionServicioRequestDTO {
    private String servicioId;
    private TipoExcepcionEnum tipo;
    private Date fechaInicio;
    private Date fechaFinal;
    private String descripcion;
}
