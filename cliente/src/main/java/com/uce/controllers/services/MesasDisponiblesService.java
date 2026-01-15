package com.uce.controllers.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uce.logic.usercases.MesasDisponiblesUserCase;

@RestController
public class MesasDisponiblesService {

    @Autowired
    private MesasDisponiblesUserCase userCase;

    @GetMapping("/consultar-mesas")
    public String consultarMesasDisponibles(
        @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime fechaHora) {

        var resultado = userCase.consultarMesasDisponibles(fechaHora);

        return resultado.fold(
            disponibles -> "Disponibilidad para " + fechaHora + ": " + disponibles + " mesas libres.",
            error -> "No se pudo realizar la consulta: " + error.getMessage()
        );
    }
    
}
