package com.disenofinal.celtion.entity;

import com.disenofinal.celtion.enums.EstadoUsuarioEnum;
import com.disenofinal.celtion.enums.RolUsuarioEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "usuarios")
public class Usuario {
    @Id
    private String id;
    private String nombre;
    private String apellido;
    private String email;
    private String contrasena;
    private String telefono;
    private RolUsuarioEnum rol;
    private String biografia;
    private Date fechaNacimiento;
    private String fotoPerfil;
    private EstadoUsuarioEnum estado;
}
