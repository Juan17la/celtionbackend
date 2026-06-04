package com.disenofinal.celtion.dto.request;

import com.disenofinal.celtion.enums.RolUsuarioEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDTO {
    private String nombre;
    private String apellido;
    private String email;
    private String contrasena;
    private String telefono;
    private RolUsuarioEnum rol;
    private String biografia;
    private Date fechaNacimiento;
}
