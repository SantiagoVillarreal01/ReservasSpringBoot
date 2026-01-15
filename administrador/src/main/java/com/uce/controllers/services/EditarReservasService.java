package com.uce.controllers.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uce.logic.usercases.EditarReservasUserCase;


@RestController
public class EditarReservasService {

    @Autowired
    private EditarReservasUserCase userCase;


    @GetMapping("/editar-fecha")
    public String editarFechaReserva(
        @RequestParam("id")String reservaId, 
        @RequestParam("fecha") 
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime nuevaFecha) {
        var resultado = userCase.editarFechaReserva(reservaId, nuevaFecha);

        return resultado.fold(
            reserva -> "Éxito: La reserva " + reserva.getReservaId() + " ha sido movida al " + reserva.getFechaHoraReserva(),
            error -> "Error al cambiar fecha: " + error.getMessage()
        );
    }

    @GetMapping("/editar-comensales")
    public String editarNumeroComensales(
        @RequestParam("id")String reservaId, 
        @RequestParam("comensales") int nuevoNumeroComensales) {

        var resultado = userCase.editarNumeroComensalesReserva(reservaId, nuevoNumeroComensales);

        return resultado.fold(
            reserva -> "Éxito: Ahora la reserva " + reserva.getReservaId() + " es para " + reserva.getNumeroComensales() + " personas.",
            error -> "Error al cambiar comensales: " + error.getMessage()
        );
    }

    @GetMapping("/cancelar-reserva")
    public String cancelarReserva(@RequestParam("id")String reservaId) {

        var resultado = userCase.cancelarReserva(reservaId);

        return resultado.fold(
            reserva -> "Éxito: La reserva " + reserva.getReservaId() + " ha sido CANCELADA.",
            error -> "Error al cancelar: " + error.getMessage()
        );
    }
    
}
