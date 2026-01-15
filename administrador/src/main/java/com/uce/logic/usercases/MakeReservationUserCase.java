package com.uce.logic.usercases;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.uce.logic.validators.RestaurantInfo;
import com.uce.data.entities.ReservaEntity;
import com.uce.data.entities.UsuarioEntity;
import com.uce.data.repository.ReservationRepository;
import com.uce.data.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import com.uce.controllers.services.EmailService;
import com.uce.logic.validators.Result;
import com.uce.logic.validators.UUIDReservers;

@Service
public class MakeReservationUserCase {

    @Autowired
    private ReservationRepository reservaRepo;

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private EmailService emailService;

    @Autowired
    private RestaurantInfo restaurantInfo;

    @Transactional
    public Result<ReservaEntity> makeReservation(String nombre, String apellido, Integer edad, String email,  LocalDateTime fechaReserva, int numeroComensales) {

        if (numeroComensales <= 0 || email == null) {
            return Result.failure(new IllegalArgumentException("Datos inválidos"));
        }

        int mesasNecesarias = (int)Math.ceil((double)numeroComensales / restaurantInfo.comensalesPorMesa());
        long mesasOcupadas = reservaRepo.sumarMesasOcupadasPorFecha(fechaReserva);

        if (mesasOcupadas + mesasNecesarias > restaurantInfo.numeroMesas()) {
        return Result.failure(new IllegalStateException("No hay suficientes mesas disponibles para " + numeroComensales + " personas."));
        }

        long personasReservadas = reservaRepo.contarComensalesPorFechaHora(fechaReserva);
        if (personasReservadas + numeroComensales > restaurantInfo.capacidadMaxima()) {
            return Result.failure(new IllegalStateException("Capacidad del restaurante excedida"));
        }

        UsuarioEntity usuario = usuarioRepo.findByEmail(email)
                .orElseGet(() -> {
                    UsuarioEntity nuevo = UsuarioEntity.builder()
                            .userId(java.util.UUID.randomUUID().toString())
                            .nombre(nombre)
                            .apellido(apellido)
                            .edad(edad)
                            .email(email)
                            .build();
                    return usuarioRepo.save(nuevo);
                });

        var reserva = ReservaEntity.builder()
                .reservaId(UUIDReservers.generateRandomCode())
                .usuario(usuario)
                .fechaHoraReserva(fechaReserva)
                .estadoReserva("CONFIRMADA")
                .mesasReservadas(mesasNecesarias)
                .numeroComensales(numeroComensales)
                .build();

        try {
            ReservaEntity guardada = reservaRepo.save(reserva);

            String statusEmail = emailService.sendEmail(email, guardada.getReservaId());
            System.out.println("Notificación: " + statusEmail);
            
            return Result.success(guardada);
        } catch (Exception e) {
            return Result.failure(e);
        }
    }

}