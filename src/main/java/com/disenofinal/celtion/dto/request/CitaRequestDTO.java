package com.disenofinal.celtion.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaRequestDTO {
    private String servicioId;
    private String clienteId;
    private String profesionalId;
    private Date fechaHora;
    private Double montoPago;
}
