package com.uce.controllers.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.uce.logic.usercases.MakeReservationUserCase;
import com.uce.logic.validators.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.format.annotation.DateTimeFormat;

@RestController
public class MakeReservationService{ 
    
    @Autowired
    private MakeReservationUserCase userCase; 
    
    @GetMapping("/make-reservation")
    public String makeReservation(
        @RequestParam("name") String nombre, 
        @RequestParam("lastname") String apellido, 
        @RequestParam("age") Integer edad,
        @RequestParam("gmail") String email, 
        @RequestParam("date") 
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime fechaReserva, 
        @RequestParam("people") int numeroComensales) { 

        var resultadoReserva = userCase.makeReservation(nombre, apellido, edad, email, fechaReserva, numeroComensales); 
        
        return resultadoReserva.fold(
            val -> "Reserva exitosa. Codigo: " + val.getReservaId(),
            ex -> "Error al hacer la reserva: " + ex.getMessage()
        );
    } 
}

