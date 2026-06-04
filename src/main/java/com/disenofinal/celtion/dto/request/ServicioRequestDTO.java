package com.disenofinal.celtion.dto.request;

import com.disenofinal.celtion.enums.TipoPagoEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServicioRequestDTO {
    private String nombre;
    private String descripcion;
    private String tipoServicio;
    private Double precioHora;
    private TipoPagoEnum tipoPago;
    private String profesionalId;
}
