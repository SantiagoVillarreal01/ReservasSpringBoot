package com.uce.logic.validators;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RestaurantInfo {

    @Value("${restaurant.capacidad-maxima:100}") 
    private int capacidad;

    @Value("${restaurant.numero-mesas:20}")
    private int numeroMesas;

    @Value("${restaurant.email}")
    private String email;

    @Value("${restaurant.password}")
    private String password;

    public int capacidadMaxima() {
        return capacidad;
    }

    public int numeroMesas() {
        return numeroMesas;
    }

    public int comensalesPorMesa() {
        return capacidad / numeroMesas;
    }

    public String email() {
        return email;
    }

    public String password() {
        return password;
    }

}
