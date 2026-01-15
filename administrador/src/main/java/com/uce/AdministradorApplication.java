package com.uce;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.uce.controllers.services.EditarReservasService;
import com.uce.controllers.services.MakeReservationService;
import com.uce.controllers.services.ListarReservasService;

@SpringBootApplication
public class AdministradorApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdministradorApplication.class, args);
	}


	@Bean
    public CommandLineRunner adminAction(
            MakeReservationService reservaService, 
            ListarReservasService listarService, 
            EditarReservasService editarService) {
        
        return args -> {
   /*
            System.out.println("\n[PASO 1] Creando reserva de prueba...");
            String resultadoNueva = reservaService.makeReservation(
                    "Santiago",
				 "Villarreal",
				  25, 
				  "santiagovillarreal2323@gmail.com", 
                    LocalDateTime.of(2028, 11, 15, 20, 0), 
					4
            );
            System.out.println(resultadoNueva);

			 
			String resultadoFecha = editarService.editarFechaReserva("AYSAGG", LocalDateTime.of(2029, 12, 30, 21, 30));
            System.out.println(resultadoFecha);
			String resultadoComensales = editarService.editarNumeroComensales("AYSAGG", 90);
            System.out.println(resultadoComensales);

            

            String resultadoComensales = editarService.editarNumeroComensales(idPrueba, 90);
            System.out.println(resultadoComensales);

            

			*/
			String resultadoCancelacion = editarService.cancelarReserva("AYSAGG");
            System.out.println(resultadoCancelacion);
			
            String reporte = listarService.listarReservas();
            //System.out.println(reporte);

        };
    }
}
