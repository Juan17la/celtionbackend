package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.Reasignacion;
import com.disenofinal.celtion.enums.EstadoReasignacionEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReasignacionRepository extends MongoRepository<Reasignacion, String> {
    Optional<Reasignacion> findByCitaOriginalId(String citaOriginalId);
    Optional<Reasignacion> findByCitaNuevaId(String citaNuevaId);
    List<Reasignacion> findByEstado(EstadoReasignacionEnum estado);
}
