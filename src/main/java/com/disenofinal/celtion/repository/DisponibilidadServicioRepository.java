package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.DisponibilidadServicio;
import com.disenofinal.celtion.enums.DiasSemanaEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DisponibilidadServicioRepository extends MongoRepository<DisponibilidadServicio, String> {
    Optional<DisponibilidadServicio> findByServicioId(String servicioId);
    List<DisponibilidadServicio> findByDiasSemanaContaining(DiasSemanaEnum dia);
}
