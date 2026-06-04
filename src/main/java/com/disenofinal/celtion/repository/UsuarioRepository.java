package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.Usuario;
import com.disenofinal.celtion.enums.EstadoUsuarioEnum;
import com.disenofinal.celtion.enums.RolUsuarioEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    Optional<Usuario> findByEmail(String email);
    List<Usuario> findByRol(RolUsuarioEnum rol);
    List<Usuario> findByEstado(EstadoUsuarioEnum estado);
    boolean existsByEmail(String email);
    List<Usuario> findAllByRolAndEstado(RolUsuarioEnum rol, EstadoUsuarioEnum estado);
}
