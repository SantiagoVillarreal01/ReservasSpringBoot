package com.uce.controllers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uce.logic.usercases.EmailUserCase;

@RestController
public class EmailService {

    @Autowired
    private EmailUserCase userCase;

    @GetMapping("/send-email")
    public String sendEmail(
        @RequestParam("to")    
        String emailDestino, 
        @RequestParam("id") 
        String reservaId) {
        var resultado = userCase.enviarConfirmacion(emailDestino, reservaId);
        return resultado.fold(
            val -> val,
            ex -> "Error al enviar el correo: " + ex.getMessage()
        );
    }
    
}