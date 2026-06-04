package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.ExcepcionServicio;
import com.disenofinal.celtion.enums.TipoExcepcionEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ExcepcionServicioRepository extends MongoRepository<ExcepcionServicio, String> {
    List<ExcepcionServicio> findByServicioId(String servicioId);
    List<ExcepcionServicio> findByTipo(TipoExcepcionEnum tipo);
    List<ExcepcionServicio> findByFechaInicioBetween(Date inicio, Date fin);
}
