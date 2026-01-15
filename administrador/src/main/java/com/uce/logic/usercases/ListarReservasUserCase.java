package com.uce.logic.usercases;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.data.entities.ReservaEntity;
import com.uce.data.repository.ReservationRepository;
import com.uce.logic.validators.Result;

@Service
public class ListarReservasUserCase {
    
    @Autowired
    private ReservationRepository reservaRepo;

    public Result<List<ReservaEntity>> obtenerReservas() {
        try {
            var reservas = reservaRepo.findAllByOrderByFechaHoraReservaAsc();
            return Result.success(reservas);
        } catch (Exception e) {
            return Result.failure(e);
        }
    }

}
