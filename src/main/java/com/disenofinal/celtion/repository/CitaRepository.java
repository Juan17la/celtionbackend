package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.Cita;
import com.disenofinal.celtion.enums.CitaEstadoEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface CitaRepository extends MongoRepository<Cita, String> {
    List<Cita> findByClienteId(String clienteId);
    List<Cita> findByProfesionalId(String profesionalId);
    List<Cita> findByServicioId(String servicioId);
    List<Cita> findByEstado(CitaEstadoEnum estado);
    List<Cita> findByClienteIdAndEstado(String clienteId, CitaEstadoEnum estado);
    List<Cita> findByProfesionalIdAndFechaHoraBetween(String profesionalId, Date inicio, Date fin);
    List<Cita> findByProfesionalIdAndEstado(String profesionalId, CitaEstadoEnum estado);
}
