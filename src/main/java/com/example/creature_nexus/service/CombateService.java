package com.example.creature_nexus.service;

import com.example.creature_nexus.dto.ResultadoRondaDTO;
import com.example.creature_nexus.model.Criatura;
import org.springframework.stereotype.Service;

@Service
public class CombateService {

    public ResultadoRondaDTO resolverRonda(Criatura jugadaJugador, Criatura jugadaRival) {
        int ataqueJ = jugadaJugador.getAtaque();
        int defensaJ = jugadaJugador.getDefensa();
        String elemJ = jugadaJugador.getElemento().getNombre();

        int ataqueR = jugadaRival.getAtaque();
        int defensaR = jugadaRival.getDefensa();
        String elemR = jugadaRival.getElemento().getNombre();

        int bonoJ = 0;
        int bonoR = 0;

        // Comprobar ventaja de elementos
        if (tieneVentaja(elemJ, elemR)) {
            bonoJ = 3;
        } else if (tieneVentaja(elemR, elemJ)) {
            bonoR = 3;
        }

        // Daño Neto = Max(0, Ataque + Bonificación - Defensa del rival)
        int danoNetoJugador = Math.max(0, (ataqueJ + bonoJ) - defensaR);
        int danoNetoRival = Math.max(0, (ataqueR + bonoR) - defensaJ);

        String ganador;
        if (danoNetoJugador > danoNetoRival) {
            ganador = "JUGADOR";
        } else if (danoNetoRival > danoNetoJugador) {
            ganador = "RIVAL";
        } else {
            ganador = "EMPATE";
        }

        // Crear explicación textual legible de la ronda
        StringBuilder explicacion = new StringBuilder();
        explicacion.append(jugadaJugador.getNombre()).append(" (").append(elemJ).append(")");
        if (bonoJ > 0) explicacion.append(" ¡+3 Ventaja!");
        explicacion.append(" causó ").append(danoNetoJugador).append(" de daño vs ");

        explicacion.append(jugadaRival.getNombre()).append(" (").append(elemR).append(")");
        if (bonoR > 0) explicacion.append(" ¡+3 Ventaja!");
        explicacion.append(" que causó ").append(danoNetoRival).append(" de daño.");

        return new ResultadoRondaDTO(ganador, explicacion.toString(), jugadaJugador, jugadaRival);
    }

    private boolean tieneVentaja(String elemAtacante, String elemDefensor) {
        return ("Fuego".equalsIgnoreCase(elemAtacante) && "Planta".equalsIgnoreCase(elemDefensor)) ||
                ("Planta".equalsIgnoreCase(elemAtacante) && "Agua".equalsIgnoreCase(elemDefensor)) ||
                ("Agua".equalsIgnoreCase(elemAtacante) && "Fuego".equalsIgnoreCase(elemDefensor));
    }
}

