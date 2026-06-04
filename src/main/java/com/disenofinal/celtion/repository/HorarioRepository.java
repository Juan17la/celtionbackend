package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.Horario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface HorarioRepository extends MongoRepository<Horario, String> {
    List<Horario> findByDisponibilidadServicioId(String disponibilidadId);
    List<Horario> findByHoraInicioBetween(Date inicio, Date fin);
}
