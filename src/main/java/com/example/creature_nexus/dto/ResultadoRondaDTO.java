package com.example.creature_nexus.dto;

import com.example.creature_nexus.model.Criatura;

public class ResultadoRondaDTO {
    private String ganador;
    private String explicacion;
    private Criatura cartaJugador;
    private Criatura cartaRival;


    public ResultadoRondaDTO(String ganador, String explicacion, Criatura cartaJugador, Criatura cartaRival) {
        this.ganador = ganador;
        this.explicacion = explicacion;
        this.cartaJugador = cartaJugador;
        this.cartaRival = cartaRival;
    }

    public String getGanador() {
        return ganador;
    }

    public String getExplicacion() {
        return explicacion;
    }

    public Criatura getCartaJugador() {
        return cartaJugador;
    }

    public Criatura getCartaRival() {
        return cartaRival;
    }
}
