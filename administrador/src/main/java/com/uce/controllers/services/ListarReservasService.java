package com.uce.controllers.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.transaction.annotation.Transactional;
import com.uce.data.entities.ReservaEntity;
import com.uce.logic.usercases.ListarReservasUserCase;

@RestController
public class ListarReservasService {

    @Autowired
    private ListarReservasUserCase userCase;

    @Transactional(readOnly = true)
    @GetMapping("/listar-reservas")
    public String listarReservas() {
        var resultado = userCase.obtenerReservas();

        return resultado.fold(
            lista -> {
                if (lista.isEmpty()) {
                    return "La base de datos está VACÍA.";
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Se encontraron ").append(lista.size()).append(" reservas:\n");
                
                lista.forEach(r -> {
                    sb.append(String.format("ID: %-8s | Fecha: %-16s | Cliente: %-12s | Personas: %d | Mesas: %d | Estado: %s\n",
                        r.getReservaId(), 
                        r.getFechaHoraReserva(), 
                        r.getUsuario().getNombre(),
                        r.getNumeroComensales(),
                        r.getMesasReservadas(),
                        r.getEstadoReserva()));
                });
                System.out.println(sb.toString()); 
                return sb.toString();
            },

            error -> "Error al listar reservas: " + error.getMessage()
        );
    }
}
