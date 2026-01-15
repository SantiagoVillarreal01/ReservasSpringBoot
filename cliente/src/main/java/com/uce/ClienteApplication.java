package com.uce;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.uce.controllers.services.MakeReservationService;
import com.uce.controllers.services.MesasDisponiblesService;

@SpringBootApplication
public class ClienteApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClienteApplication.class, args);
	}

	@Bean
    public CommandLineRunner demo(MakeReservationService service, MesasDisponiblesService disponibilidad) {
        return args -> {
 
            for (int i = 0; i < 3; i++) {
                int numeroComensales = (int) (Math.random() * 8) + 1; 
                
                String respuesta = service.makeReservation(
                        "Santiago",
                        "Villarreal",
                        23,
                        "santiagovillarreal2323@gmail.com",
                        LocalDateTime.of(2027, 3, 28, 11, 0),
                        numeroComensales
                );

                System.out.println("Resultado: " + respuesta);
            }

            System.out.println("\nCONSULTA DE DISPONIBILIDAD:");
			String mesas = disponibilidad.consultarMesasDisponibles(LocalDateTime.of(2026, 12, 25, 19, 0));
            System.out.println(mesas);
        };
    }

}
