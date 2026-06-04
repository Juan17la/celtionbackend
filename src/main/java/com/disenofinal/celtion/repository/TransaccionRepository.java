package com.disenofinal.celtion.repository;

import com.disenofinal.celtion.entity.Transaccion;
import com.disenofinal.celtion.enums.EstadoTransaccionEnum;
import com.disenofinal.celtion.enums.TipoOperacionTransaccionEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransaccionRepository extends MongoRepository<Transaccion, String> {
    Optional<Transaccion> findByCitaId(String citaId);
    List<Transaccion> findByUsuarioId(String usuarioId);
    List<Transaccion> findByEstado(EstadoTransaccionEnum estado);
    List<Transaccion> findByTipoOperacion(TipoOperacionTransaccionEnum tipo);
    List<Transaccion> findByUsuarioIdAndEstado(String usuarioId, EstadoTransaccionEnum estado);
}
