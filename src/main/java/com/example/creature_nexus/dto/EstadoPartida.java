package com.example.creature_nexus.dto;

import com.example.creature_nexus.model.Criatura;
import com.example.creature_nexus.model.Mazo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EstadoPartida {

    private String alias;
    private Mazo mazoJugador;
    private Mazo mazoRival;
    private int tipoPartida;
    private int rondaActual = 1;

    private List<Criatura> mazoRestanteJugador = new ArrayList<>();
    private List<Criatura> mazoRestanteRival = new ArrayList<>();

    private List<Criatura> manoJugador = new ArrayList<>();

    private int rondasGanadasJugador = 0;
    private int rondasGanadasRival = 0;
    private int rondasEmpatadas = 0;

    private ResultadoRondaDTO ultimoResultado;

    public void iniciar(String alias, Mazo jugador, Mazo rival, int tipoPartida) {
        this.alias = alias;
        this.mazoJugador = jugador;
        this.mazoRival = rival;
        this.tipoPartida = tipoPartida;
        this.rondaActual = 1;

        this.mazoRestanteJugador = new ArrayList<>(jugador.getCriaturas());
        this.mazoRestanteRival = new ArrayList<>(rival.getCriaturas());

        Collections.shuffle(this.mazoRestanteJugador);
        Collections.shuffle(this.mazoRestanteRival);

        this.manoJugador.clear();
        for (int i = 0; i < 3 && !mazoRestanteJugador.isEmpty(); i++) {
            manoJugador.add(mazoRestanteJugador.remove(0));
        }
    }

    public boolean esFinDePartida() {
        return rondaActual > tipoPartida;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public Mazo getMazoJugador() {
        return mazoJugador;
    }

    public void setMazoJugador(Mazo mazoJugador) {
        this.mazoJugador = mazoJugador;
    }

    public Mazo getMazoRival() {
        return mazoRival;
    }

    public void setMazoRival(Mazo mazoRival) {
        this.mazoRival = mazoRival;
    }

    public int getTipoPartida() {
        return tipoPartida;
    }

    public void setTipoPartida(int tipoPartida) {
        this.tipoPartida = tipoPartida;
    }

    public int getRondaActual() {
        return rondaActual;
    }

    public void setRondaActual(int rondaActual) {
        this.rondaActual = rondaActual;
    }

    public List<Criatura> getMazoRestanteJugador() {
        return mazoRestanteJugador;
    }

    public void setMazoRestanteJugador(List<Criatura> mazoRestanteJugador) {
        this.mazoRestanteJugador = mazoRestanteJugador;
    }

    public List<Criatura> getMazoRestanteRival() {
        return mazoRestanteRival;
    }

    public void setMazoRestanteRival(List<Criatura> mazoRestanteRival) {
        this.mazoRestanteRival = mazoRestanteRival;
    }

    public List<Criatura> getManoJugador() {
        return manoJugador;
    }

    public void setManoJugador(List<Criatura> manoJugador) {
        this.manoJugador = manoJugador;
    }

    public int getRondasGanadasJugador() {
        return rondasGanadasJugador;
    }

    public void setRondasGanadasJugador(int rondasGanadasJugador) {
        this.rondasGanadasJugador = rondasGanadasJugador;
    }

    public int getRondasGanadasRival() {
        return rondasGanadasRival;
    }

    public void setRondasGanadasRival(int rondasGanadasRival) {
        this.rondasGanadasRival = rondasGanadasRival;
    }

    public int getRondasEmpatadas() {
        return rondasEmpatadas;
    }

    public void setRondasEmpatadas(int rondasEmpatadas) {
        this.rondasEmpatadas = rondasEmpatadas;
    }

    public ResultadoRondaDTO getUltimoResultado() {
        return ultimoResultado;
    }

    public void setUltimoResultado(ResultadoRondaDTO ultimoResultado) {
        this.ultimoResultado = ultimoResultado;
    }
}
