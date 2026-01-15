package com.uce.logic.usercases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.uce.logic.validators.RestaurantInfo;
import com.uce.logic.validators.Result;

@Service
public class EmailUserCase {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private RestaurantInfo restaurantInfo;

    public Result<String> enviarConfirmacion(String emailDestino, String reservaId) {
        try{

            SimpleMailMessage message = new SimpleMailMessage();
            
            message.setFrom(restaurantInfo.email());
            message.setTo(emailDestino);
            message.setSubject("Confirmación de reserva");
            message.setText("Su reserva ha sido confirmada.\n\nID de reserva: " + reservaId);

            mailSender.send(message);
            return Result.success("Correo enviado correctamente a " + emailDestino);
            
        } catch (Exception e) {
            return Result.failure(new Exception("Error al enviar el correo: " + e.getMessage()));
        }
    
    }
    
}
