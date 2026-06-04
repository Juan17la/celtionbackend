package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.Calificacion;
import com.disenofinal.celtion.enums.EstadoCalificacionEnum;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CalificacionRepository extends MongoRepository<Calificacion, String> {
    Optional<Calificacion> findByCitaId(String citaId);
    List<Calificacion> findByClienteId(String clienteId);
    List<Calificacion> findByProfesionalId(String profesionalId);
    List<Calificacion> findByServicioId(String servicioId);

    @Aggregation(pipeline = {
        "{ $match: { 'profesionalId': ?0 } }",
        "{ $group: { _id: null, promedio: { $avg: '$estrellas' } } }"
    })
    Optional<Double> findAverageEstrellasByProfesionalId(String profesionalId);

    List<Calificacion> findByEstado(EstadoCalificacionEnum estado);
}
