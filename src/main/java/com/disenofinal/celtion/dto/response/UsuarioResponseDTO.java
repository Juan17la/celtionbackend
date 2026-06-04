package com.disenofinal.celtion.dto.response;

import com.disenofinal.celtion.enums.EstadoUsuarioEnum;
import com.disenofinal.celtion.enums.RolUsuarioEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDTO {
    private String id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private RolUsuarioEnum rol;
    private EstadoUsuarioEnum estado;
    private String fotoPerfil;
}
