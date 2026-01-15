package com.uce.logic.usercases;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.uce.data.entities.ReservaEntity;
import com.uce.data.repository.ReservationRepository;
import com.uce.logic.validators.RestaurantInfo;
import com.uce.logic.validators.Result;

@Service
public class EditarReservasUserCase {
    
    @Autowired
    private ReservationRepository reservaRepo;

    @Autowired
    private RestaurantInfo restaurantInfo;


    @Transactional
    public Result<ReservaEntity> editarFechaReserva( String reservaId, LocalDateTime nuevaFechaHora) {
        ReservaEntity reserva = reservaRepo.findById(reservaId).orElse(null);
        if (reserva == null) {
            return Result.failure(new IllegalArgumentException("Reserva no encontrada"));
        }

        long personasReservadas = reservaRepo.contarComensalesPorFechaHora(nuevaFechaHora);
        if (personasReservadas + reserva.getNumeroComensales() > restaurantInfo.capacidadMaxima()) {
            return Result.failure(new IllegalStateException("No hay capacidad de personas en el nuevo horario"));
        }

        long mesasReservadas = reservaRepo.sumarMesasOcupadasPorFecha(nuevaFechaHora);
        if (mesasReservadas + reserva.getMesasReservadas() > restaurantInfo.numeroMesas()) {
            return Result.failure(new IllegalStateException("No hay mesas disponibles en el nuevo horario"));
        }

        reserva.setFechaHoraReserva(nuevaFechaHora);
        reservaRepo.save(reserva);
        return Result.success(reserva);
    }

    @Transactional
    public Result<ReservaEntity> editarNumeroComensalesReserva(String reservaId, int nuevosComensales) {
        ReservaEntity reserva = reservaRepo.findById(reservaId).orElse(null);

        if (reserva == null) {
            return Result.failure(new IllegalArgumentException("Reserva no encontrada"));
        }

        long personasReservadas = reservaRepo.contarComensalesPorFechaHora(reserva.getFechaHoraReserva()) - reserva.getNumeroComensales();
        if (personasReservadas + nuevosComensales > restaurantInfo.capacidadMaxima()) {
            return Result.failure(new IllegalStateException("Capacidad de personas excedida"));
        }

        int mesasNecesarias = (int) Math.ceil((double) nuevosComensales / restaurantInfo.comensalesPorMesa());
        long mesasReservadas = reservaRepo.sumarMesasOcupadasPorFecha(reserva.getFechaHoraReserva()) - reserva.getMesasReservadas();
        if (mesasReservadas + mesasNecesarias > restaurantInfo.numeroMesas()) {
            return Result.failure(new IllegalStateException("No hay suficientes mesas físicas para este cambio"));
        }

        reserva.setNumeroComensales(nuevosComensales);
        reserva.setMesasReservadas(mesasNecesarias);
        reservaRepo.save(reserva);

        return Result.success(reserva);
    }

    @Transactional
    public Result<ReservaEntity> cancelarReserva(String reservaId) {

        return reservaRepo.findById(reservaId)
        .map(reserva -> {
            reserva.setEstadoReserva("CANCELADA");
            reserva.setNumeroComensales(0);
            reserva.setMesasReservadas(0);
            return Result.success(reservaRepo.save(reserva));
        })
        .orElseGet(() -> Result.failure(new IllegalArgumentException("Reserva no encontrada")));
    }
}
