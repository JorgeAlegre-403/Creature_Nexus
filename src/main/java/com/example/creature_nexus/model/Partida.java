package com.example.creature_nexus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "partida")
public class Partida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "El alias del jugador no puede estar vacío")
    @Size(max = 50, message = "El alias no puede superar los 50 caracteres")
    @Column(nullable = false, length = 50)
    private String alias;

    @NotBlank(message = "El nombre del mazo del jugador es obligatorio")
    @Column(name = "nombre_mazo_jugador", nullable = false, length = 100)
    private String nombreMazoJugador;


    @NotBlank(message = "El nombre del mazo del rival es obligatorio")
    @Column(name = "nombre_mazo_rival", nullable = false, length = 100)
    private String nombreMazoRival;

    @Column(name = "tipo_partida", nullable = false)
    private int tipoPartida;

    @Column(name = "rondas_ganadas_jugador", nullable = false)
    private int rondasGanadasJugador;

    @Column(name = "rondas_ganadas_rival", nullable = false)
    private int rondasGanadasRival;

    @Column(name = "rondas_empatadas", nullable = false)
    private int rondasEmpatadas;

    @NotBlank(message = "El resultado de la partida es obligatorio")
    @Column(nullable = false, length = 20)
    private String resultado;

    @NotNull
    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;


    public Partida(Long id, String alias, String nombreMazoJugador, int tipoPartida, int rondasGanadasJugador, int rondasGanadasRival, int rondasEmpatadas, String resultado, LocalDateTime fechaHora) {
        this.id = id;
        this.alias = alias;
        this.nombreMazoJugador = nombreMazoJugador;
        this.tipoPartida = tipoPartida;
        this.rondasGanadasJugador = rondasGanadasJugador;
        this.rondasGanadasRival = rondasGanadasRival;
        this.rondasEmpatadas = rondasEmpatadas;
        this.resultado = resultado;
        this.fechaHora = LocalDateTime.now();
    }


    public Partida() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getNombreMazoJugador() {
        return nombreMazoJugador;
    }

    public void setNombreMazoJugador(String nombreMazoJugador) {
        this.nombreMazoJugador = nombreMazoJugador;
    }

    public int getTipoPartida() {
        return tipoPartida;
    }

    public void setTipoPartida(int tipoPartida) {
        this.tipoPartida = tipoPartida;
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

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
}
