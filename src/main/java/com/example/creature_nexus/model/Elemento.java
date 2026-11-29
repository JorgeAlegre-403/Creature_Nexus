package com.example.creature_nexus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "elemento")
public class Elemento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    @NotBlank(message = "El nombre del elemento no puede estar vacío")
    @Size(max = 50, message = "El nombre del elemento no puede superar los 50 caracteres")
    private String nombre;

    @Column(name = "imagen_predeterminada", length = 255)
    private String imagenPredeterminada;

    @OneToMany(mappedBy = "elemento", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Criatura> criatura = new ArrayList<>();

    public Elemento() {
    }

    public Elemento(String nombre, String imagenPredeterminada) {
        this.nombre = nombre;
        this.imagenPredeterminada = imagenPredeterminada;
    }

    public Elemento(Long id, String nombre, String imagenPredeterminada) {
        this.id = id;
        this.nombre = nombre;
        this.imagenPredeterminada = imagenPredeterminada;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImagenPredeterminada() {
        return imagenPredeterminada;
    }

    public void setImagenPredeterminada(String imagenPredeterminada) {
        this.imagenPredeterminada = imagenPredeterminada;
    }

    public List<Criatura> getCriatura() {
        return criatura;
    }

    public void setCriatura(List<Criatura> criatura) {
        this.criatura = criatura;
    }
}
