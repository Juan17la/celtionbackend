package com.disenofinal.celtion.dto.response;

import com.disenofinal.celtion.enums.EstadoServicioEnum;
import com.disenofinal.celtion.enums.TipoPagoEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServicioResponseDTO {
    private String id;
    private String nombre;
    private String descripcion;
    private String tipoServicio;
    private Double precioHora;
    private TipoPagoEnum tipoPago;
    private Double calificacionPromedio;
    private EstadoServicioEnum estado;
    private UsuarioResponseDTO profesional;
}
