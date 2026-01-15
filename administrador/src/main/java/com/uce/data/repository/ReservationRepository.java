package com.uce.data.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.uce.data.entities.ReservaEntity;

@Repository
public interface ReservationRepository extends JpaRepository<ReservaEntity, String> {

    @Query("SELECT r FROM Reserva r JOIN FETCH r.usuario ORDER BY r.fechaHoraReserva ASC")
    List<ReservaEntity> findAllByOrderByFechaHoraReservaAsc();

    @Query("SELECT COALESCE(SUM(r.numeroComensales), 0) FROM Reserva r WHERE r.fechaHoraReserva = :fechaHora AND r.estadoReserva != 'CANCELADA'")
    long contarComensalesPorFechaHora(@Param("fechaHora") LocalDateTime fechaHora);

    @Query("SELECT COALESCE(SUM(r.mesasReservadas), 0) FROM Reserva r WHERE r.fechaHoraReserva = :fecha AND r.estadoReserva != 'CANCELADA'")
    long sumarMesasOcupadasPorFecha(@Param("fecha") LocalDateTime fecha);
}
