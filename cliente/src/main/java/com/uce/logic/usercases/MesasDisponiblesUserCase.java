package com.uce.logic.usercases;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.data.repository.ReservationRepository;
import com.uce.logic.validators.RestaurantInfo;
import com.uce.logic.validators.Result;


@Service
public class MesasDisponiblesUserCase {

    @Autowired
    private ReservationRepository reservaRepo;

    @Autowired
    private RestaurantInfo restaurantInfo;

    public Result<Integer> consultarMesasDisponibles(LocalDateTime fechaHora) {

        try {
            long mesasOcupadas = reservaRepo.sumarMesasOcupadasPorFecha(fechaHora);
            int disponibles = restaurantInfo.numeroMesas() - (int) mesasOcupadas;
            return Result.success(Math.max(disponibles, 0));
        } catch (Exception e) {
            return Result.failure(new Exception("Error al conectar con la base de datos para consultar disponibilidad."));
        }
    }
    
}
