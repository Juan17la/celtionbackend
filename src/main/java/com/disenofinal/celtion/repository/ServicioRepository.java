package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.Servicio;
import com.disenofinal.celtion.enums.EstadoServicioEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicioRepository extends MongoRepository<Servicio, String> {
    List<Servicio> findByProfesionalId(String profesionalId);
    List<Servicio> findByEstado(EstadoServicioEnum estado);
    List<Servicio> findByTipoServicio(String tipoServicio);
    List<Servicio> findByProfesionalIdAndEstado(String profesionalId, EstadoServicioEnum estado);
}
